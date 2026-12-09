package com.example.igor.fish_log.application.mapper;

import com.example.igor.fish_log.application.domain.dto.fish_species.response.FishSpecieResponseDTO;
import com.example.igor.fish_log.application.domain.entities.FishSpecies;

public class FishSpeciesMapper {

    public static FishSpecieResponseDTO toResponseDto(FishSpecies fishSpecies){
        return FishSpecieResponseDTO.builder()
                .id(fishSpecies.getId())
                .commonName(fishSpecies.getCommonName())
                .scientificName(fishSpecies.getScientificName())
                .description(fishSpecies.getDescription())
                .build();
    }

}
