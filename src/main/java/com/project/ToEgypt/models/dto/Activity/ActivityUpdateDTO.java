package com.project.ToEgypt.models.dto.Activity;

import com.project.ToEgypt.models.enums.ActivityType;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class ActivityUpdateDTO {

    @NotNull(message = "ID is required for update")
    private Long id;

    @Size(max = 100, message = "Name cannot exceed 100 characters")
    private String name;

    @Size(min = 10, message = "Description must be at least 10 characters long")
    private String description;

    private ActivityType type;
    private String price;
    private String duration;
    private String imageUrl;

    private Long destinationId;

    private Long attractionId;
}
