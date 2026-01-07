package com.project.ToEgypt.models.dto.Hotel;

import com.project.ToEgypt.models.enums.HotelType;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class HotelResponseDTO {
    private Long id;
    private String name;
    private String description;
    private String address;
    private String imageUrl;
    private HotelType type;
    private double rating;
    private String priceStart;
    private List<String> amenities;
    private Long destinationId;
    private String destinationName;
    private Long attractionId;
    private String attractionName;
}
