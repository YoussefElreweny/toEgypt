package com.project.ToEgypt.models.dto.Destination;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class DestinationCreateDTO {

    @NotBlank(message = "Name is required")
    @Size(max = 100, message = "Name cannot exceed 100 characters")
    private String name;

    @NotBlank(message = "Description is required")
    private String description;

    private String location;
    private String highlights;

    @NotBlank(message = "Cover image URL is required")
    private String coverImageUrl;
}