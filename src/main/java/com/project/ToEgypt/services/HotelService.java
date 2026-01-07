package com.project.ToEgypt.services;

import com.project.ToEgypt.models.dto.Hotel.HotelResponseDTO;
import com.project.ToEgypt.models.Constants.Constants;
import com.project.ToEgypt.models.Entities.Hotel;
import com.project.ToEgypt.models.dto.Hotel.HotelCreateDTO;
import com.project.ToEgypt.models.dto.Hotel.HotelUpdateDTO;
import com.project.ToEgypt.repositories.HotelRepository;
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
public class HotelService {
    private final HotelRepository hotelRepository;
    private final DestinationRepository destinationRepository;
    private final AttractionRepository attractionRepository;

    public HotelService(HotelRepository hotelRepository, DestinationRepository destinationRepository,
            AttractionRepository attractionRepository) {
        this.hotelRepository = hotelRepository;
        this.destinationRepository = destinationRepository;
        this.attractionRepository = attractionRepository;
    }

    public List<HotelResponseDTO> getAllHotels() {
        return hotelRepository.findAll().stream()
                .map(this::mapToResponseDTO)
                .collect(Collectors.toList());
    }

    public Optional<HotelResponseDTO> getHotelById(Long id) {
        return hotelRepository.findById(id)
                .map(this::mapToResponseDTO);
    }

    private HotelResponseDTO mapToResponseDTO(Hotel hotel) {
        HotelResponseDTO dto = new HotelResponseDTO();
        dto.setId(hotel.getId());
        dto.setName(hotel.getName());
        dto.setDescription(hotel.getDescription());
        dto.setAddress(hotel.getAddress());
        dto.setImageUrl(hotel.getImageUrl());
        dto.setType(hotel.getType());
        dto.setRating(hotel.getRating());
        dto.setPriceStart(hotel.getPriceStart() > 0 ? "$" + hotel.getPriceStart() : "Free");
        if (hotel.getAmenities() != null && !hotel.getAmenities().isEmpty()) {
            dto.setAmenities(List.of(hotel.getAmenities().split(";")));
        }
        if (hotel.getDestination() != null) {
            dto.setDestinationId(hotel.getDestination().getId());
            dto.setDestinationName(hotel.getDestination().getName());
        }
        if (hotel.getAttraction() != null) {
            dto.setAttractionId(hotel.getAttraction().getId());
            dto.setAttractionName(hotel.getAttraction().getName());
        }
        return dto;
    }

    public Hotel createHotel(HotelCreateDTO dto) {
        log.info("Creating Hotel");
        Hotel hotel = new Hotel();
        hotel.setName(dto.getName());
        hotel.setDescription(dto.getDescription());
        hotel.setAddress(dto.getAddress());
        hotel.setImageUrl(dto.getImageUrl());
        hotel.setType(dto.getType());
        hotel.setRating(dto.getRating());
        hotel.setPriceStart(Integer.parseInt(dto.getPriceStart().replaceAll("[^0-9]", "0")));
        hotel.setAmenities(dto.getAmenities());

        if (dto.getDestinationId() != null) {
            destinationRepository.findById(dto.getDestinationId()).ifPresent(hotel::setDestination);
        }

        if (dto.getAttractionId() != null) {
            attractionRepository.findById(dto.getAttractionId()).ifPresent(hotel::setAttraction);
        }

        hotel.setCreatedAt(LocalDateTime.now());
        hotel.setCreatedBy(Constants.ANONYMOUS);

        return hotelRepository.save(hotel);
    }

    public boolean updateHotelFields(HotelUpdateDTO dto) {
        log.info("Updating Hotel: {}", dto.getId());

        Optional<Hotel> optHotel = hotelRepository.findById(dto.getId());

        if (optHotel.isEmpty())
            return false;

        Hotel hotel = optHotel.get();

        if (dto.getName() != null)
            hotel.setName(dto.getName());
        if (dto.getDescription() != null)
            hotel.setDescription(dto.getDescription());
        if (dto.getAddress() != null)
            hotel.setAddress(dto.getAddress());
        if (dto.getImageUrl() != null)
            hotel.setImageUrl(dto.getImageUrl());
        if (dto.getType() != null)
            hotel.setType(dto.getType());

        if (dto.getPriceStart() != null)
            hotel.setPriceStart(Integer.parseInt(dto.getPriceStart().replaceAll("[^0-9]", "0")));
        if (dto.getAmenities() != null)
            hotel.setAmenities(dto.getAmenities());

        hotel.setRating(dto.getRating());

        if (dto.getDestinationId() != null) {
            destinationRepository.findById(dto.getDestinationId()).ifPresent(hotel::setDestination);
        }

        if (dto.getAttractionId() != null) {
            attractionRepository.findById(dto.getAttractionId()).ifPresent(hotel::setAttraction);
        }

        hotel.setUpdatedAt(LocalDateTime.now());
        hotel.setUpdatedBy("SYSTEM");

        hotelRepository.save(hotel);
        return true;
    }

    public boolean deleteHotel(Long id) {
        if (hotelRepository.existsById(id)) {
            hotelRepository.deleteById(id);
            return true;
        }
        return false;
    }
}
