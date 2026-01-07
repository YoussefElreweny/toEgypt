package com.project.ToEgypt.services;

import com.project.ToEgypt.models.dto.Event.EventResponseDTO;
import com.project.ToEgypt.models.Constants.Constants;
import com.project.ToEgypt.models.Entities.Event;
import com.project.ToEgypt.models.dto.Event.EventCreateDTO;
import com.project.ToEgypt.models.dto.Event.EventUpdateDTO;
import com.project.ToEgypt.repositories.EventRepository;
import com.project.ToEgypt.repositories.DestinationRepository;
import com.project.ToEgypt.repositories.AttractionRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Slf4j
@Service
public class EventService {
    private final EventRepository eventRepository;
    private final DestinationRepository destinationRepository;
    private final AttractionRepository attractionRepository;

    public EventService(EventRepository eventRepository, DestinationRepository destinationRepository,
            AttractionRepository attractionRepository) {
        this.eventRepository = eventRepository;
        this.destinationRepository = destinationRepository;
        this.attractionRepository = attractionRepository;
    }

    public List<EventResponseDTO> getAllEvents() {
        return eventRepository.findAll().stream()
                .map(this::mapToResponseDTO)
                .collect(Collectors.toList());
    }

    public Optional<EventResponseDTO> getEventById(Long id) {
        return eventRepository.findById(id)
                .map(this::mapToResponseDTO);
    }

    private EventResponseDTO mapToResponseDTO(Event event) {
        EventResponseDTO dto = new EventResponseDTO();
        dto.setId(event.getId());
        dto.setName(event.getName());
        dto.setDescription(event.getDescription());
        dto.setStartDate(event.getStartDate());
        dto.setEndDate(event.getEndDate());
        dto.setType(event.getType());
        dto.setImageUrl(event.getImageUrl());
        dto.setDate(event.getDate());
        dto.setMonth(event.getMonth());
        dto.setLocation(event.getLocation());
        if (event.getDestination() != null) {
            dto.setDestinationId(event.getDestination().getId());
            dto.setDestinationName(event.getDestination().getName());
        }
        if (event.getAttraction() != null) {
            dto.setAttractionId(event.getAttraction().getId());
            dto.setAttractionName(event.getAttraction().getName());
        }
        return dto;
    }

    public Event createEvent(EventCreateDTO dto) {
        log.info("Creating Event");
        Event event = new Event();
        event.setName(dto.getName());
        event.setDescription(dto.getDescription());
        event.setStartDate(dto.getStartDate());
        event.setEndDate(dto.getEndDate());
        event.setType(dto.getType());
        event.setImageUrl(dto.getImageUrl());
        event.setDate(dto.getDate());
        event.setMonth(dto.getMonth());
        event.setLocation(dto.getLocation());

        if (dto.getDestinationId() != null) {
            destinationRepository.findById(dto.getDestinationId()).ifPresent(event::setDestination);
        }

        if (dto.getAttractionId() != null) {
            attractionRepository.findById(dto.getAttractionId()).ifPresent(event::setAttraction);
        }

        event.setCreatedAt(LocalDateTime.now());
        event.setCreatedBy(Constants.ANONYMOUS);

        return eventRepository.save(event);
    }

    public boolean updateEventFields(EventUpdateDTO dto) {
        log.info("Updating Event: {}", dto.getId());

        Optional<Event> optEvent = eventRepository.findById(dto.getId());

        if (optEvent.isEmpty())
            return false;

        Event event = optEvent.get();

        if (dto.getName() != null)
            event.setName(dto.getName());
        if (dto.getDescription() != null)
            event.setDescription(dto.getDescription());
        if (dto.getStartDate() != null)
            event.setStartDate(dto.getStartDate());
        if (dto.getEndDate() != null)
            event.setEndDate(dto.getEndDate());
        if (dto.getType() != null)
            event.setType(dto.getType());
        if (dto.getImageUrl() != null)
            event.setImageUrl(dto.getImageUrl());
        if (dto.getDate() != null)
            event.setDate(dto.getDate());
        if (dto.getMonth() != null)
            event.setMonth(dto.getMonth());
        if (dto.getLocation() != null)
            event.setLocation(dto.getLocation());

        if (dto.getDestinationId() != null) {
            destinationRepository.findById(dto.getDestinationId()).ifPresent(event::setDestination);
        }

        if (dto.getAttractionId() != null) {
            attractionRepository.findById(dto.getAttractionId()).ifPresent(event::setAttraction);
        }

        event.setUpdatedAt(LocalDateTime.now());
        event.setUpdatedBy("SYSTEM");

        eventRepository.save(event);
        return true;
    }

    public boolean deleteEvent(Long id) {
        if (eventRepository.existsById(id)) {
            eventRepository.deleteById(id);
            return true;
        }
        return false;
    }
}
