package com.project.ToEgypt.controllers;

import com.project.ToEgypt.models.dto.Destination.DestinationResponseDTO;
import com.project.ToEgypt.services.DestinationService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/api/destinations")
public class DestinationController {

    private DestinationService destinationService;

    public DestinationController(DestinationService destinationService) {
        this.destinationService = destinationService;
    }

    @GetMapping("")
    public List<DestinationResponseDTO> getAllDestinations() {
        return destinationService.getAllDestinations();
    }

    @GetMapping("/{id}")
    public ResponseEntity<DestinationResponseDTO> getDestination(@PathVariable Long id) {
        return destinationService.getDestinationById(id)
                .map(destination -> ResponseEntity.ok(destination))
                .orElse(ResponseEntity.status(HttpStatus.NOT_FOUND).build());
    }
    // @GetMapping("/getdestinationbyID")
    // public Destination getDestination(@RequestParam Long id) {
    // return destinationService.getDestinationById(id)
    // .orElseThrow(() -> new DestinationNotFoundException("Destination not
    // found"));
    // } if we used the
    // @ResponseStatus(HttpStatus.NOT_FOUND) in the exception class we can use this
    // method directly here without exception handler class.

}

//
//
//
// Method 1: Return Optional from Service
// public Optional<Destination> getDestinationById(Long id) {
// return destinationRepository.findById(id);
// }
//
//
// Service just returns Optional.
//
// Controller checks Optional.isPresent() or Optional.orElseThrow().
//
// Exception handling is optional, you handle missing values manually in the
// controller.
//
// Flexible, common when you want to decide response in controller.
//
// Method 2: Throw custom exception + @ExceptionHandler (no @ResponseStatus on
// exception class)
// public Destination getDestinationById(Long id) {
// return destinationRepository.findById(id)
// .orElseThrow(() -> new DestinationNotFoundException("Destination not
// found"));
// }
//
//
// Service throws a custom exception if not found.
//
// Controller just calls service.
//
// Global exception handler (@ControllerAdvice or @RestControllerAdvice) maps
// DestinationNotFoundException → 404.
//
// Clean separation: service is only business logic, handler decides HTTP
// response.
//
// Recommended for professional REST APIs.
//
// Method 3: Throw custom exception + @ResponseStatus on exception class
// @ResponseStatus(HttpStatus.NOT_FOUND)
// public class DestinationNotFoundException extends RuntimeException { ... }
//
//
// Service throws the exception.
//
// No need for an @ExceptionHandler if you only care about HTTP status +
// message.
//
// Spring automatically sends 404 if this exception is thrown.
//
// Simpler for straightforward errors, but less flexible if you want a custom
// response body.