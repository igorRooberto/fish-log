package com.example.igor.fish_log.application.mapper;

import com.example.igor.fish_log.application.domain.dto._catch.request.CatchRequestDTO;
import com.example.igor.fish_log.application.domain.dto._catch.response.CatchResponseDTO;
import com.example.igor.fish_log.application.domain.dto._catch.response.CatchSummaryDTO;
import com.example.igor.fish_log.application.domain.entities.Catch;
import com.example.igor.fish_log.application.domain.entities.FishSpecies;
import com.example.igor.fish_log.application.domain.entities.FishingTrip;
import java.util.List;

public class CatchMapper {

    public static Catch toEntity(CatchRequestDTO requestDTO, FishingTrip fishingTrip,
                                 FishSpecies fishSpecies) {
        return Catch.builder()
                .weight(requestDTO.weight())
                .length(requestDTO.length())
                .caughtAt(requestDTO.caughtAt())
                .notes(requestDTO.notes())
                .fishingTrip(fishingTrip)
                .fishSpecies(fishSpecies)
                .build();
    }

    public static CatchResponseDTO toResponseDTO(Catch catchSaved){
        return CatchResponseDTO.builder()
                .id(catchSaved.getId())
                .weight(catchSaved.getWeight())
                .length(catchSaved.getLength())
                .caughtAt(catchSaved.getCaughtAt())
                .notes(catchSaved.getNotes())
                .fishSpecie(FishSpeciesMapper.toResponseDto(catchSaved.getFishSpecies()))
                .build();
    }

    public static List<CatchSummaryDTO> ListCatchesToListCatchSummaryDTO(List<Catch> catchList) {
        return catchList.stream().map(c ->
                CatchSummaryDTO.builder()
                        .id(c.getId())
                        .fishSpecieSummaryDTO(FishSpeciesMapper.toSummaryDTO(c.getFishSpecies()))
                        .build()).toList();
    }
}
