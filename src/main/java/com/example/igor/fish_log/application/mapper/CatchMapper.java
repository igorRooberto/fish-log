package com.example.igor.fish_log.application.mapper;

import com.example.igor.fish_log.application.domain.dto._catch.request.CatchRequestDTO;
import com.example.igor.fish_log.application.domain.dto._catch.response.CatchResponseDTO;
import com.example.igor.fish_log.application.domain.entities.Catch;
import com.example.igor.fish_log.application.domain.entities.FishSpecies;
import com.example.igor.fish_log.application.domain.entities.FishingTrip;
import java.util.List;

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

    public static List<CatchResponseDTO> ListCatchesToListCatchResponseDTO(List<Catch> catchList){
        return catchList.stream().map( c ->
                CatchResponseDTO.builder()
                        .id(c.getId())
                        .weight(c.getWeight())
                        .length(c.getLength())
                        .caughtAt(c.getCaughtAt())
                        .notes(c.getNotes())
                        .fishSpecie(FishSpeciesMapper.toResponseDto(c.getFishSpecies()))
                        .build()).toList();
    }
}
