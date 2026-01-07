package com.project.ToEgypt.controllers;

import com.project.ToEgypt.models.dto.Hotel.HotelResponseDTO;
import com.project.ToEgypt.services.HotelService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/api/hotels")
public class HotelsController {

    private final HotelService hotelService;

    public HotelsController(HotelService hotelService) {
        this.hotelService = hotelService;
    }

    @GetMapping("")
    public List<HotelResponseDTO> getAllHotels() {
        return hotelService.getAllHotels();
    }

    @GetMapping("/{id}")
    public ResponseEntity<HotelResponseDTO> getHotelById(@PathVariable Long id) {
        return hotelService.getHotelById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

}
