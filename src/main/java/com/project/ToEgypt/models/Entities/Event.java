package com.project.ToEgypt.models.Entities;

import com.project.ToEgypt.models.BaseEntity;
import com.project.ToEgypt.models.enums.EventType;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@EqualsAndHashCode(callSuper = false)
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Event extends BaseEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String description;
    private LocalDate startDate;
    private LocalDate endDate;
    private String date; // for display string like "Dec 02 - Dec 10"
    private String month;
    private String location;
    @Enumerated(EnumType.STRING)
    private EventType type; // Cultural, Music, Festival, etc.
    private String imageUrl;

    // Mandatory
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "destination_id", referencedColumnName = "id", nullable = false)
    // @JsonBackReference
    private Destination destination;

    // Optional
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "attraction_id", nullable = true)
    private Attraction attraction;

}
