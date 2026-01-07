package com.project.ToEgypt.ExceptionHandlers;

import com.project.ToEgypt.controllers.DestinationController;
import com.project.ToEgypt.models.Response;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice(assignableTypes = DestinationController.class)
public class DestinationExceptionHandler {

    @ExceptionHandler(Exception.class)
    public ResponseEntity<Response> handleDestinationNotFound(
            Exception ex) {

        Response response = new Response();
        response.setStatusCode("404");
        response.setStatusMsg(ex.getMessage());

        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(response);
    }
}
