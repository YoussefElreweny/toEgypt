package com.project.ToEgypt.models.dto.Destination;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.*;

@Setter
@Getter
public class DestinationUpdateDTO {

    @NotNull(message = "Id is required")
    private Long id;

    @Size(max = 100, message = "Name cannot exceed 100 characters")
    private String name;
    private String description;
    private String location;
    private String highlights;
    private String updatedBy;
    private String coverImageUrl; // for hero image or thumbnail
}
