package com.project.ToEgypt.ExceptionHandlers;

import com.project.ToEgypt.ExceptionHandlers.exceptions.AttractionNotFoundException;
import com.project.ToEgypt.models.Response;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice(basePackages = "com.project.ToEgypt.controllers")
public class AttractionExceptionHandler {

    @ExceptionHandler(AttractionNotFoundException.class)
    public ResponseEntity<Response> handleAttractionNotFound(
            AttractionNotFoundException ex
    ) {
        Response response = new Response();
        response.setStatusCode("404");
        response.setStatusMsg(ex.getMessage());

        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(response);
    }
}