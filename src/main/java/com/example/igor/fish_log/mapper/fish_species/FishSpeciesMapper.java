package com.example.igor.fish_log.mapper.fish_species;

import com.example.igor.fish_log.domain.dto.fish_species.request.FishSpecieRequestDTO;
import com.example.igor.fish_log.domain.dto.fish_species.request.FishSpecieResponseDTO;
import com.example.igor.fish_log.domain.entities.FishSpecies;

public class FishSpeciesMapper {

    public static FishSpecies toEntity(FishSpecieRequestDTO requestDTO){
        return FishSpecies.builder()
                .commonName(requestDTO.commonName())
                .scientificName(requestDTO.scientificName())
                .description(requestDTO.description())
                .build();
    }

    public static FishSpecieResponseDTO toResponseDto(FishSpecies fishSpecies){
        return FishSpecieResponseDTO.builder()
                .commonName(fishSpecies.getCommonName())
                .scientificName(fishSpecies.getScientificName())
                .description(fishSpecies.getDescription())
                .build();
    }
}
