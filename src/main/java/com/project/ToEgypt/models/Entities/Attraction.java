package com.project.ToEgypt.models.Entities;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.project.ToEgypt.models.BaseEntity;
import com.project.ToEgypt.models.enums.AttractionType;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@EqualsAndHashCode(callSuper = false)
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Attraction extends BaseEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String description;
    @Enumerated(EnumType.STRING)
    private AttractionType type; // Beach, Museum, Historical, Nature, Shopping
    private String imageUrl;
    private double rating;
    private int reviews;
    private String priceLevel;
    private String highlights; // Semicolon separated

    // Mandatory
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "destination_id", referencedColumnName = "id", nullable = false)
    // @JsonBackReference only needed if not using dto
    private Destination destination;

    // Optional link
    @OneToMany(mappedBy = "attraction")
    private List<Activity> activities;
}
