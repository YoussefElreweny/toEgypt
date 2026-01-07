package com.project.ToEgypt.models.dto.Event;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.PastOrPresent;

import com.project.ToEgypt.models.enums.EventType;
import lombok.Data;
import java.time.LocalDate;

@Data
public class EventUpdateDTO {
    @NotNull(message = "ID is required for update")
    private Long id;
    @Size(max = 100, message = "Name cannot exceed 100 characters")
    private String name;
    private String description;
    @PastOrPresent
    private LocalDate startDate;
    @FutureOrPresent
    private LocalDate endDate;
    private EventType type;
    private String imageUrl;
    private String date;
    private String month;
    private String location;
    private Long destinationId;
    private Long attractionId;
}
