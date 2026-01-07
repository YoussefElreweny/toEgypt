package com.project.ToEgypt.models.dto.Destination;

import com.project.ToEgypt.models.dto.Attraction.AttractionResponseDTO;
import com.project.ToEgypt.models.dto.Activity.ActivityResponseDTO;
import com.project.ToEgypt.models.dto.Hotel.HotelResponseDTO;
import com.project.ToEgypt.models.dto.Event.EventResponseDTO;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class DestinationResponseDTO {
    private Long id;
    private String name;
    private String description;
    private String location;
    private List<String> highlights;
    private String coverImageUrl;
    private List<AttractionResponseDTO> attractions;
    private List<ActivityResponseDTO> activities;
    private List<HotelResponseDTO> hotels;
    private List<EventResponseDTO> events;
}
