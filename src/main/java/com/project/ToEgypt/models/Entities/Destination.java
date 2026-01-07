package com.project.ToEgypt.models.Entities;

import com.project.ToEgypt.models.BaseEntity;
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
public class Destination extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String description;
    private String location;
    private String highlights; // Semicolon separated
    private String coverImageUrl; // for hero image or thumbnail

    @OneToMany(mappedBy = "destination")
    // @JsonManagedReference only needed if not using dto
    private List<Attraction> attractions;

    @OneToMany(mappedBy = "destination")
    private List<Activity> activities;

    @OneToMany(mappedBy = "destination")
    private List<Hotel> hotels;

    @OneToMany(mappedBy = "destination")
    private List<Event> events;

}
