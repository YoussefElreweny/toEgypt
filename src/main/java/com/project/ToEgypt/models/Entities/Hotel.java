package com.project.ToEgypt.models.Entities;

import com.project.ToEgypt.models.BaseEntity;
import com.project.ToEgypt.models.enums.HotelType;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@Data
@EqualsAndHashCode(callSuper = false)
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Hotel extends BaseEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String description;
    private String address;
    private String imageUrl;
    @Enumerated(EnumType.STRING)
    private HotelType type; // Luxury, Mid-range, Budget
    private double rating;
    private int priceStart;
    private String amenities; // Semicolon separated

    // Mandatory
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "destination_id", referencedColumnName = "id", nullable = false)
    private Destination destination;

    // Optional (near attraction)
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "attraction_id", referencedColumnName = "id", nullable = true)
    private Attraction attraction;

}
