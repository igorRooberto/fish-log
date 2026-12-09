package com.example.igor.fish_log.application.domain.dto.fish_species.response;

import lombok.Builder;

@Builder
public record FishSpecieResponseDTO(

        Long id,
        String commonName,
        String scientificName,
        String description
) {
}
