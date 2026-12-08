package com.example.igor.fish_log.application.mapper;

import com.example.igor.fish_log.application.domain.dto._catch.request.CatchRequestDTO;
import com.example.igor.fish_log.application.domain.dto._catch.response.CatchResponseDTO;
import com.example.igor.fish_log.application.domain.entities.Catch;
import com.example.igor.fish_log.application.domain.entities.FishSpecies;
import com.example.igor.fish_log.application.domain.entities.FishingTrip;

public class CatchMapper {

    public static Catch toEntity(CatchRequestDTO requestDTO, FishingTrip fishingTrip,
                                 FishSpecies fishSpecies){
        return Catch.builder()
                .weight(requestDTO.weight())
                .length(requestDTO.length())
                .caughtAt(requestDTO.caughtAt())
                .notes(requestDTO.notes())
                .fishingTrip(fishingTrip)
                .fishSpecies(fishSpecies)
                .build();
    }

    public static CatchResponseDTO toResponseDTO(Catch fishCatch) {
        return CatchResponseDTO.builder()
                .id(fishCatch.getId())
                .weight(fishCatch.getWeight())
                .length(fishCatch.getLength())
                .caughtAt(fishCatch.getCaughtAt())
                .notes(fishCatch.getNotes())
                .fishingTripId(fishCatch.getFishingTrip().getId())
                .fishSpeciesId(fishCatch.getFishSpecies().getId())
                .build();
    }
}
