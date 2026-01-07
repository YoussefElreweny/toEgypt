package com.project.ToEgypt.services;

import com.project.ToEgypt.models.dto.Attraction.AttractionResponseDTO;
import com.project.ToEgypt.models.dto.Activity.ActivityResponseDTO;
import com.project.ToEgypt.models.dto.Attraction.AttractionCreateDTO;
import com.project.ToEgypt.models.dto.Attraction.AttractionUpdateDTO;
import com.project.ToEgypt.models.Entities.Attraction;
import com.project.ToEgypt.models.Constants.Constants;
import com.project.ToEgypt.repositories.AttractionRepository;
import com.project.ToEgypt.repositories.DestinationRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@Slf4j
public class AttractionService {
    private final AttractionRepository attractionRepository;
    private final DestinationRepository destinationRepository;

    public AttractionService(AttractionRepository attractionRepository, DestinationRepository destinationRepository) {
        this.attractionRepository = attractionRepository;
        this.destinationRepository = destinationRepository;
    }

    public List<AttractionResponseDTO> getAllAttractions() {
        return attractionRepository.findAll().stream()
                .map(this::mapToResponseDTO)
                .collect(Collectors.toList());
    }

    public Optional<AttractionResponseDTO> getAttractionById(Long id) {
        return attractionRepository.findById(id)
                .map(this::mapToResponseDTO);
    }

    private AttractionResponseDTO mapToResponseDTO(Attraction attraction) {
        AttractionResponseDTO dto = new AttractionResponseDTO();
        dto.setId(attraction.getId());
        dto.setName(attraction.getName());
        dto.setDescription(attraction.getDescription());
        dto.setType(attraction.getType());
        dto.setImageUrl(attraction.getImageUrl());
        dto.setRating(attraction.getRating());
        dto.setReviews(attraction.getReviews());
        dto.setPriceLevel(attraction.getPriceLevel());

        if (attraction.getHighlights() != null && !attraction.getHighlights().isEmpty()) {
            dto.setHighlights(List.of(attraction.getHighlights().split(";")));
        }

        if (attraction.getDestination() != null) {
            dto.setDestinationId(attraction.getDestination().getId());
            dto.setDestinationName(attraction.getDestination().getName());
        }
        if (attraction.getActivities() != null) {
            dto.setActivities(attraction.getActivities().stream()
                    .map(activity -> {
                        ActivityResponseDTO aDto = new ActivityResponseDTO();
                        aDto.setId(activity.getId());
                        aDto.setName(activity.getName());
                        aDto.setDescription(activity.getDescription());
                        aDto.setType(activity.getType());
                        aDto.setPrice(activity.getPrice());
                        aDto.setDuration(activity.getDuration());
                        aDto.setImageUrl(activity.getImageUrl());
                        aDto.setAttractionId(attraction.getId());
                        aDto.setAttractionName(attraction.getName());
                        if (attraction.getDestination() != null) {
                            aDto.setDestinationId(attraction.getDestination().getId());
                            aDto.setDestinationName(attraction.getDestination().getName());
                        }
                        return aDto;
                    })
                    .collect(Collectors.toList()));
        }
        return dto;
    }

    public Attraction createAttraction(AttractionCreateDTO dto) {
        Attraction attraction = new Attraction();
        attraction.setName(dto.getName());
        attraction.setDescription(dto.getDescription());
        attraction.setType(dto.getType());
        attraction.setImageUrl(dto.getImageUrl());
        attraction.setRating(dto.getRating());
        attraction.setReviews(dto.getReviews());
        attraction.setPriceLevel(dto.getPriceLevel());
        attraction.setHighlights(dto.getHighlights());

        if (dto.getDestinationId() != null) {
            destinationRepository.findById(dto.getDestinationId())
                    .ifPresent(attraction::setDestination);
        }

        attraction.setCreatedAt(LocalDateTime.now());
        attraction.setCreatedBy(Constants.ANONYMOUS);
        return attractionRepository.save(attraction);
    }

    @Transactional
    public boolean updateAttractionFields(AttractionUpdateDTO dto) {
        log.info("Attraction update entity: {}", dto.getId());

        Optional<Attraction> optAttraction = attractionRepository.findById(dto.getId());

        if (optAttraction.isEmpty())
            return false;

        Attraction attraction = optAttraction.get();

        if (dto.getName() != null)
            attraction.setName(dto.getName());
        if (dto.getDescription() != null)
            attraction.setDescription(dto.getDescription());
        if (dto.getType() != null)
            attraction.setType(dto.getType());
        if (dto.getImageUrl() != null)
            attraction.setImageUrl(dto.getImageUrl());
        if (dto.getRating() >= 0)
            attraction.setRating(dto.getRating());
        if (dto.getReviews() >= 0)
            attraction.setReviews(dto.getReviews());
        if (dto.getPriceLevel() != null)
            attraction.setPriceLevel(dto.getPriceLevel());
        if (dto.getHighlights() != null)
            attraction.setHighlights(dto.getHighlights());

        if (dto.getDestinationId() != null) {
            destinationRepository.findById(dto.getDestinationId())
                    .ifPresent(attraction::setDestination);
        }

        attraction.setUpdatedBy(dto.getUpdatedBy() != null ? dto.getUpdatedBy() : "SYSTEM");
        attraction.setUpdatedAt(LocalDateTime.now());
        // Entity is automatically saved when transaction commits due to @Transactional

        log.info("Attraction updated entity: {}", attraction);

        return true;
    }

    public boolean deleteAttraction(Long id) {
        if (attractionRepository.existsById(id)) {
            attractionRepository.deleteById(id);
            return true;
        }
        return false;
    }
}
