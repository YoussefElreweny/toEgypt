package com.project.ToEgypt.models.dto.Event;

import com.project.ToEgypt.models.enums.EventType;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class EventResponseDTO {
    private Long id;
    private String name;
    private String description;
    private LocalDate startDate;
    private LocalDate endDate;
    private EventType type;
    private String imageUrl;
    private String date;
    private String month;
    private String location;
    private Long destinationId;
    private String destinationName;
    private Long attractionId;
    private String attractionName;
}
