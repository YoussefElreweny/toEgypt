package com.project.ToEgypt.ExceptionHandlers.exceptions;


import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.NOT_FOUND)
public class AttractionNotFoundException extends RuntimeException {
    public AttractionNotFoundException(Long id) {
        super("Attraction not found with id: " + id);
    }
}
