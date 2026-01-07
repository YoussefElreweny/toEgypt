package com.project.ToEgypt.models.dto.Attraction;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import com.project.ToEgypt.models.enums.AttractionType;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AttractionUpdateDTO {
    @NotNull(message = "ID is required for update")
    private Long id;
    @Size(max = 100, message = "Name cannot exceed 100 characters")
    private String name;
    private String description;
    private AttractionType type;
    private String imageUrl;
    private double rating;
    private int reviews;
    private String priceLevel;
    private String highlights;
    private String updatedBy;
    private Long destinationId;
}
