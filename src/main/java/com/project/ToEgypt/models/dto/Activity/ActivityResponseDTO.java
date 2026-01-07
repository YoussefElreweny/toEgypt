package com.project.ToEgypt.models.dto.Activity;

import com.project.ToEgypt.models.enums.ActivityType;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ActivityResponseDTO {
    private Long id;
    private String name;
    private String description;
    private ActivityType type;
    private String price;
    private String duration;
    private String imageUrl;
    private Long destinationId;
    private String destinationName;
    private Long attractionId;
    private String attractionName;
}
