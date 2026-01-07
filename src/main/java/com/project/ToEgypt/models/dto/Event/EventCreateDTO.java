package com.project.ToEgypt.models.dto.Event;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.PastOrPresent;

import com.project.ToEgypt.models.enums.EventType;
import lombok.Data;
import java.time.LocalDate;

@Data
public class EventCreateDTO {
    @NotBlank(message = "Name is required")
    @Size(max = 100, message = "Name cannot exceed 100 characters")
    private String name;
    @NotBlank(message = "Description is required")
    private String description;
    @NotNull(message = "Start date is required")
    @PastOrPresent(message = "Start date cannot be in the future")
    private LocalDate startDate;
    @NotNull(message = "End date is required")
    @FutureOrPresent(message = "End date cannot be in the past")
    private LocalDate endDate;
    @NotNull(message = "Event type is required")
    private EventType type;
    @NotBlank(message = "Image URL is required")
    private String imageUrl;
    private String date;
    private String month;
    private String location;
    @NotNull(message = "Destination ID is required")
    private Long destinationId;
    private Long attractionId;
}
