package com.example.igor.fish_log.mapper;

import com.example.igor.fish_log.domain.dto.fishing_trip.request.FishingTripRequestDTO;
import com.example.igor.fish_log.domain.dto.fishing_trip.response.FishingTripResponseDTO;
import com.example.igor.fish_log.domain.entities.FishingTrip;

public class FishingTripMapper {

    public static FishingTrip toEntity(FishingTripRequestDTO requestDTO) {
        return FishingTrip.builder()
                .startDateTime(requestDTO.startDateTime())
                .endDateTime(requestDTO.endDateTime())
                .location(requestDTO.location())
                .notes(requestDTO.notes())
                .build();
    }

    public static FishingTripResponseDTO toResponseDTO(FishingTrip fishingTrip) {
        return FishingTripResponseDTO.builder()
                .id(fishingTrip.getId())
                .startDateTime(fishingTrip.getStartDateTime())
                .endDateTime(fishingTrip.getEndDateTime())
                .location(fishingTrip.getLocation())
                .notes(fishingTrip.getNotes())
                .build();
    }
}
