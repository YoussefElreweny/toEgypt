package com.project.ToEgypt.models.dto.Hotel;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import com.project.ToEgypt.models.enums.HotelType;
import lombok.Data;

@Data
public class HotelCreateDTO {
    @NotBlank(message = "Name is required")
    @Size(max = 100, message = "Name cannot exceed 100 characters")
    private String name;
    @NotBlank(message = "Description is required")
    private String description;
    @NotBlank(message = "Address is required")
    private String address;
    @NotBlank(message = "Image URL is required")
    private String imageUrl;
    @NotNull(message = "Hotel type is required")
    private HotelType type;
    @Min(value = 0, message = "Rating must be at least 0")
    @Max(value = 5, message = "Rating must be at most 5")
    private double rating;
    private String priceStart;
    private String amenities;
    @NotNull(message = "Destination ID is required")
    private Long destinationId;
    private Long attractionId;
}
