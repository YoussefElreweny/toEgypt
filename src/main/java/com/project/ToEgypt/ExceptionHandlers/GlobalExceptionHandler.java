package com.project.ToEgypt.ExceptionHandlers;

import com.project.ToEgypt.models.Response;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.annotation.Order;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

@Slf4j
@RestControllerAdvice
@Order(1)
public class GlobalExceptionHandler extends ResponseEntityExceptionHandler {


    @Override
    public ResponseEntity<Object> handleMethodArgumentNotValid(MethodArgumentNotValidException ex, HttpHeaders headers, HttpStatusCode status, WebRequest request){

        String errorMsg = ex.getBindingResult()
                .getFieldErrors()
                .stream()
                .map(err -> err.getField() + ": " + err.getDefaultMessage())
                .findFirst()
                .orElse("Validation failed");

        Response response = new Response(status.toString(), errorMsg);
        return new ResponseEntity(response, HttpStatus.BAD_REQUEST);
    }
    @ExceptionHandler(Exception.class)
    public ResponseEntity<Response> handleRuntime(Exception ex) {
        //log.error("Exception", ex); alreday handled with aop

        Response response = new Response();
        response.setStatusCode("400");
        response.setStatusMsg(ex.getMessage());

        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(response);
    }

}







//
//    Case A: Using @ExceptionHandler without @ResponseStatus on exception
//@GetMapping("/getdestinationbyID")
//public Destination getDestination(@RequestParam Long id) {
//        return destinationService.getDestinationById(id)
//        .orElseThrow(() -> new DestinationNotFoundException("Destination not found"));
//        }
//
//
//        You throw a custom exception from the service/controller.
//
//        Your GlobalExceptionHandler (or DestinationExceptionHandler) intercepts it:
//
//@ExceptionHandler(DestinationNotFoundException.class)
//public ResponseEntity<Response> handleDestinationNotFound(DestinationNotFoundException ex) {
//        Response response = new Response();
//        response.setStatusCode("404");
//        response.setStatusMsg(ex.getMessage()); // "Destination not found"
//        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
//        }
//
//
//        ✅ Allows custom JSON response, logging, headers, etc.
//        ✅ Flexible if you want different responses for dev vs client.
//
//        Case B: Using @ResponseStatus on exception
//@ResponseStatus(HttpStatus.NOT_FOUND)
//public class DestinationNotFoundException extends RuntimeException {
//    public DestinationNotFoundException(String msg) {
//        super(msg);
//    }
//}
//
//
//Controller/service still throws the same exception:
//
//@GetMapping("/getdestinationbyID")
//public Destination getDestination(@RequestParam Long id) {
//        return destinationService.getDestinationById(id)
//        .orElseThrow(() -> new DestinationNotFoundException("Destination not found"));
//        }
//
//
//        Spring automatically returns HTTP 404 with the exception message in the response body.
//
//        No need for a dedicated exception handler for this exception.
//
//        ⚠ Limitation: The JSON body is minimal (just the exception message). If you want custom fields like statusCode, timestamp, or headers, you still need an exception handler.