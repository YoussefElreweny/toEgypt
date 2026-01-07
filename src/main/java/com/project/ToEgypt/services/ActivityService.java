package com.project.ToEgypt.services;

import com.project.ToEgypt.models.Entities.Activity;
import com.project.ToEgypt.models.Entities.Attraction;
import com.project.ToEgypt.models.Entities.Destination;
import com.project.ToEgypt.models.dto.Activity.ActivityCreateDTO;
import com.project.ToEgypt.models.dto.Activity.ActivityUpdateDTO;
import com.project.ToEgypt.models.dto.Activity.ActivityResponseDTO;
import com.project.ToEgypt.models.Constants.Constants;
import com.project.ToEgypt.repositories.ActivityRepository;
import com.project.ToEgypt.repositories.AttractionRepository;
import com.project.ToEgypt.repositories.DestinationRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class ActivityService {

    private final ActivityRepository activityRepository;
    private final DestinationRepository destinationRepository;
    private final AttractionRepository attractionRepository;

    public ActivityService(ActivityRepository activityRepository,
            DestinationRepository destinationRepository,
            AttractionRepository attractionRepository) {
        this.activityRepository = activityRepository;
        this.destinationRepository = destinationRepository;
        this.attractionRepository = attractionRepository;
    }

    public List<ActivityResponseDTO> getAllActivities() {
        return activityRepository.findAll().stream()
                .map(this::mapToResponseDTO)
                .collect(Collectors.toList());
    }

    public ActivityResponseDTO mapToResponseDTO(Activity activity) {
        ActivityResponseDTO dto = new ActivityResponseDTO();
        dto.setId(activity.getId());
        dto.setName(activity.getName());
        dto.setDescription(activity.getDescription());
        dto.setType(activity.getType());
        dto.setPrice(activity.getPrice());
        dto.setDuration(activity.getDuration());
        dto.setImageUrl(activity.getImageUrl());
        if (activity.getDestination() != null) {
            dto.setDestinationId(activity.getDestination().getId());
            dto.setDestinationName(activity.getDestination().getName());
        }
        if (activity.getAttraction() != null) {
            dto.setAttractionId(activity.getAttraction().getId());
            dto.setAttractionName(activity.getAttraction().getName());
        }
        return dto;
    }

    public void createActivity(ActivityCreateDTO dto) {
        Activity activity = new Activity();
        activity.setName(dto.getName());
        activity.setDescription(dto.getDescription());
        activity.setType(dto.getType());
        activity.setPrice(dto.getPrice());
        activity.setDuration(dto.getDuration());
        activity.setImageUrl(dto.getImageUrl());

        if (dto.getDestinationId() != null) {
            Destination destination = destinationRepository.findById(dto.getDestinationId())
                    .orElseThrow(() -> new RuntimeException("Destination not found"));
            activity.setDestination(destination);
        }

        if (dto.getAttractionId() != null) {
            Attraction attraction = attractionRepository.findById(dto.getAttractionId())
                    .orElseThrow(() -> new RuntimeException("Attraction not found"));
            activity.setAttraction(attraction);
        }

        activity.setCreatedAt(java.time.LocalDateTime.now());
        activity.setCreatedBy(Constants.ANONYMOUS);
        activityRepository.save(activity);
    }

    public boolean updateActivity(ActivityUpdateDTO dto) {
        Optional<Activity> activityOpt = activityRepository.findById(dto.getId());
        if (activityOpt.isEmpty()) {
            return false;
        }

        Activity activity = activityOpt.get();
        if (dto.getName() != null) {
            activity.setName(dto.getName());
        }
        if (dto.getDescription() != null) {
            activity.setDescription(dto.getDescription());
        }
        if (dto.getType() != null) {
            activity.setType(dto.getType());
        }
        if (dto.getPrice() != null) {
            activity.setPrice(dto.getPrice());
        }
        if (dto.getDuration() != null) {
            activity.setDuration(dto.getDuration());
        }
        if (dto.getImageUrl() != null) {
            activity.setImageUrl(dto.getImageUrl());
        }
        if (dto.getDestinationId() != null) {
            Destination destination = destinationRepository.findById(dto.getDestinationId())
                    .orElseThrow(() -> new RuntimeException("Destination not found"));
            activity.setDestination(destination);
        }
        if (dto.getAttractionId() != null) {
            Attraction attraction = attractionRepository.findById(dto.getAttractionId())
                    .orElseThrow(() -> new RuntimeException("Attraction not found"));
            activity.setAttraction(attraction);
        }

        activity.setUpdatedAt(java.time.LocalDateTime.now());
        activity.setUpdatedBy("SYSTEM");

        activityRepository.save(activity);
        return true;
    }

    public boolean deleteActivity(Long id) {
        if (!activityRepository.existsById(id)) {
            return false;
        }
        activityRepository.deleteById(id);
        return true;
    }
}
