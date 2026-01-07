package com.project.ToEgypt.services;

import com.project.ToEgypt.models.dto.Destination.DestinationResponseDTO;
import com.project.ToEgypt.models.dto.Attraction.AttractionResponseDTO;
import com.project.ToEgypt.models.dto.Activity.ActivityResponseDTO;
import com.project.ToEgypt.models.dto.Hotel.HotelResponseDTO;
import com.project.ToEgypt.models.dto.Event.EventResponseDTO;
import com.project.ToEgypt.models.dto.Destination.DestinationCreateDTO;
import com.project.ToEgypt.models.dto.Destination.DestinationUpdateDTO;
import com.project.ToEgypt.models.Constants.Constants;
import com.project.ToEgypt.models.Entities.Destination;
import com.project.ToEgypt.repositories.DestinationRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Slf4j
@Service
public class DestinationService {
    private final DestinationRepository destinationRepository;

    public DestinationService(DestinationRepository destinationRepository) {
        this.destinationRepository = destinationRepository;
    }

    public List<DestinationResponseDTO> getAllDestinations() {
        return destinationRepository.findAll().stream()
                .map(this::mapToResponseDTO)
                .collect(Collectors.toList());
    }

    public Optional<DestinationResponseDTO> getDestinationById(Long id) {
        return destinationRepository.findById(id)
                .map(this::mapToResponseDTO);
    }

    private DestinationResponseDTO mapToResponseDTO(Destination destination) {
        DestinationResponseDTO dto = new DestinationResponseDTO();
        dto.setId(destination.getId());
        dto.setName(destination.getName());
        dto.setDescription(destination.getDescription());
        dto.setCoverImageUrl(destination.getCoverImageUrl());
        dto.setLocation(destination.getLocation());

        if (destination.getHighlights() != null && !destination.getHighlights().isEmpty()) {
            dto.setHighlights(List.of(destination.getHighlights().split(";")));
        }

        if (destination.getAttractions() != null) {
            dto.setAttractions(destination.getAttractions().stream()
                    .map(attraction -> {
                        AttractionResponseDTO aDto = new AttractionResponseDTO();
                        aDto.setId(attraction.getId());
                        aDto.setName(attraction.getName());
                        aDto.setDescription(attraction.getDescription());
                        aDto.setType(attraction.getType());
                        aDto.setImageUrl(attraction.getImageUrl());
                        aDto.setRating(attraction.getRating());
                        aDto.setReviews(attraction.getReviews());
                        aDto.setPriceLevel(attraction.getPriceLevel());
                        if (attraction.getHighlights() != null && !attraction.getHighlights().isEmpty()) {
                            aDto.setHighlights(List.of(attraction.getHighlights().split(";")));
                        }
                        aDto.setDestinationId(destination.getId());
                        aDto.setDestinationName(destination.getName());
                        return aDto;
                    })
                    .collect(Collectors.toList()));
        }

        if (destination.getActivities() != null) {
            dto.setActivities(destination.getActivities().stream()
                    .map(activity -> {
                        ActivityResponseDTO aDto = new ActivityResponseDTO();
                        aDto.setId(activity.getId());
                        aDto.setName(activity.getName());
                        aDto.setDescription(activity.getDescription());
                        aDto.setType(activity.getType());
                        aDto.setPrice(activity.getPrice());
                        aDto.setDuration(activity.getDuration());
                        aDto.setImageUrl(activity.getImageUrl());
                        aDto.setDestinationId(destination.getId());
                        aDto.setDestinationName(destination.getName());
                        return aDto;
                    })
                    .collect(Collectors.toList()));
        }

        if (destination.getHotels() != null) {
            dto.setHotels(destination.getHotels().stream()
                    .map(hotel -> {
                        HotelResponseDTO hDto = new HotelResponseDTO();
                        hDto.setId(hotel.getId());
                        hDto.setName(hotel.getName());
                        hDto.setDescription(hotel.getDescription());
                        hDto.setAddress(hotel.getAddress());
                        hDto.setImageUrl(hotel.getImageUrl());
                        hDto.setType(hotel.getType());
                        hDto.setRating(hotel.getRating());
                        hDto.setPriceStart(hotel.getPriceStart() > 0 ? "$" + hotel.getPriceStart() : "Free");
                        if (hotel.getAmenities() != null && !hotel.getAmenities().isEmpty()) {
                            hDto.setAmenities(List.of(hotel.getAmenities().split(";")));
                        }
                        hDto.setDestinationId(destination.getId());
                        hDto.setDestinationName(destination.getName());
                        return hDto;
                    })
                    .collect(Collectors.toList()));
        }

        if (destination.getEvents() != null) {
            dto.setEvents(destination.getEvents().stream()
                    .map(event -> {
                        EventResponseDTO eDto = new EventResponseDTO();
                        eDto.setId(event.getId());
                        eDto.setName(event.getName());
                        eDto.setDescription(event.getDescription());
                        eDto.setStartDate(event.getStartDate());
                        eDto.setEndDate(event.getEndDate());
                        eDto.setType(event.getType());
                        eDto.setImageUrl(event.getImageUrl());
                        eDto.setDate(event.getDate());
                        eDto.setMonth(event.getMonth());
                        eDto.setLocation(event.getLocation());
                        eDto.setDestinationId(destination.getId());
                        eDto.setDestinationName(destination.getName());
                        return eDto;
                    })
                    .collect(Collectors.toList()));
        }

        return dto;
    }
    // public Destination getDestinationById(Long id) {
    // return destinationRepository.findById(id)
    // .orElseThrow(() -> new DestinationNotFoundException("Destination not
    // found"));
    // } here to update if used
    // @ResponseStatus(HttpStatus.NOT_FOUND)

    // public Destination createDestination(Destination destination) {
    // destination.setCreatedAt(LocalDateTime.now());
    // destination.setCreatedBy(Constants.ANONYMOUS);
    // return destinationRepository.save(destination);
    // }
    public Destination createDestination(DestinationCreateDTO dto) {
        log.info("Creating destination: {}", dto.getName());
        Destination destination = new Destination();
        destination.setName(dto.getName());
        destination.setDescription(dto.getDescription());
        destination.setCoverImageUrl(dto.getCoverImageUrl());
        destination.setLocation(dto.getLocation());
        destination.setHighlights(dto.getHighlights());
        destination.setCreatedAt(LocalDateTime.now());
        destination.setCreatedBy(Constants.ANONYMOUS);
        return destinationRepository.save(destination);
    }

    // @Transactional
    public boolean updateDestinationFields(DestinationUpdateDTO dto) {
        log.info("Destination updated entity: {}");

        Optional<Destination> optDest = destinationRepository.findById(dto.getId());

        if (optDest.isEmpty())
            return false;

        Destination destination = optDest.get();

        if (dto.getName() != null)
            destination.setName(dto.getName());
        if (dto.getDescription() != null)
            destination.setDescription(dto.getDescription());
        if (dto.getCoverImageUrl() != null)
            destination.setCoverImageUrl(dto.getCoverImageUrl());
        if (dto.getLocation() != null)
            destination.setLocation(dto.getLocation());
        if (dto.getHighlights() != null)
            destination.setHighlights(dto.getHighlights());

        destination.setUpdatedBy(dto.getUpdatedBy() != null ? dto.getUpdatedBy() : "SYSTEM");
        destination.setUpdatedAt(LocalDateTime.now());
        destinationRepository.save(destination);

        log.info("Destination updated entity: {}", destination);

        // No return value from map(), just return true manually
        return true;
    }

    public boolean deleteDestination(Long id) {
        if (destinationRepository.existsById(id)) {
            destinationRepository.deleteById(id);
            return true;
        }
        return false;
    }

}
