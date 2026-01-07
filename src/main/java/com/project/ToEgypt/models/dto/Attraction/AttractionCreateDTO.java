package com.project.ToEgypt.models.dto.Attraction;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import com.project.ToEgypt.models.enums.AttractionType;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AttractionCreateDTO {
    @NotBlank(message = "Name is required")
    @Size(max = 100, message = "Name cannot exceed 100 characters")
    private String name;
    @NotBlank(message = "Description is required")
    private String description;
    @NotNull(message = "Attraction type is required")
    private AttractionType type;
    @NotBlank(message = "Image URL is required")
    private String imageUrl;
    private double rating;
    private int reviews;
    private String priceLevel;
    private String highlights;
    @NotNull(message = "Destination ID is required")
    private Long destinationId;
}
