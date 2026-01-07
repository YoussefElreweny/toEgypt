package com.project.ToEgypt.controllers;

import com.project.ToEgypt.models.dto.Attraction.AttractionResponseDTO;
import com.project.ToEgypt.services.AttractionService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/api/attractions")
public class AttractionsController {

    private AttractionService attractionService;

    public AttractionsController(AttractionService attractionService) {
        this.attractionService = attractionService;
    }

    @GetMapping("")
    public List<AttractionResponseDTO> getAllAttractions() {
        return attractionService.getAllAttractions();
    }

    @GetMapping("/{id}")
    public ResponseEntity<AttractionResponseDTO> getAttraction(@PathVariable Long id) {
        return attractionService.getAttractionById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

}
