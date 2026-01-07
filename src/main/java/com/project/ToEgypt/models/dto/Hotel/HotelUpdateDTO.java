package com.project.ToEgypt.models.dto.Hotel;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import com.project.ToEgypt.models.enums.HotelType;
import lombok.Data;

@Data
public class HotelUpdateDTO {
    @NotNull(message = "ID is required for update")
    private Long id;
    @Size(max = 100, message = "Name cannot exceed 100 characters")
    private String name;
    private String description;
    private String address;
    private String imageUrl;
    private HotelType type;
    @Min(value = 0, message = "Rating must be at least 0")
    @Max(value = 5, message = "Rating must be at most 5")
    private double rating;
    private String priceStart;
    private String amenities;
    private Long destinationId;
    private Long attractionId;
}
