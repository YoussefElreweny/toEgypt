package com.project.ToEgypt.models.dto.Attraction;

import com.project.ToEgypt.models.dto.Activity.ActivityResponseDTO;
import com.project.ToEgypt.models.enums.AttractionType;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AttractionResponseDTO {
    private Long id;
    private String name;
    private String description;
    private AttractionType type;
    private String imageUrl;
    private double rating;
    private int reviews;
    private String priceLevel;
    private List<String> highlights;
    private Long destinationId;
    private String destinationName;
    private List<ActivityResponseDTO> activities;
}
