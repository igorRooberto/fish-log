package com.example.igor.fish_log.application.mapper;

import com.example.igor.fish_log.application.domain.dto._catch.response.CatchResponseDTO;
import com.example.igor.fish_log.application.domain.dto._catch.response.CatchSummaryDTO;
import com.example.igor.fish_log.application.domain.dto.fishing_trip.request.FishingTripRequestDTO;
import com.example.igor.fish_log.application.domain.dto.fishing_trip.response.FishingTripResponseDTO;
import com.example.igor.fish_log.application.domain.dto.fishing_trip.response.FishingTripSummaryDTO;
import com.example.igor.fish_log.application.domain.entities.FishingTrip;
import com.example.igor.fish_log.authorization.domain.entities.User;

import java.util.List;

public class FishingTripMapper {

    public static FishingTrip toEntity(FishingTripRequestDTO requestDTO, User user) {
        return FishingTrip.builder()
                .startDateTime(requestDTO.startDateTime())
                .endDateTime(requestDTO.endDateTime())
                .location(requestDTO.location())
                .notes(requestDTO.notes())
                .user(user)
                .build();
    }

    public static FishingTripResponseDTO toResponseDTO(FishingTrip fishingTrip) {
        List<CatchSummaryDTO> catchSummaryDTOS = CatchMapper.ListCatchesToListCatchSummaryDTO(fishingTrip.getCatches());

        return FishingTripResponseDTO.builder()
                .id(fishingTrip.getId())
                .startDateTime(fishingTrip.getStartDateTime())
                .endDateTime(fishingTrip.getEndDateTime())
                .location(fishingTrip.getLocation())
                .notes(fishingTrip.getNotes())
                .catches(catchSummaryDTOS)
                .build();
    }

    public static FishingTripSummaryDTO toSummary(FishingTrip fishingTrip) {
        return FishingTripSummaryDTO.builder()
                .id(fishingTrip.getId())
                .startDateTime(fishingTrip.getStartDateTime())
                .endDateTime(fishingTrip.getEndDateTime())
                .location(fishingTrip.getLocation())
                .build();
    }
}
