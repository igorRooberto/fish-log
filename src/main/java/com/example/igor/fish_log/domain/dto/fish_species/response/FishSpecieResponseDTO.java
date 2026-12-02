package com.example.igor.fish_log.domain.dto.fish_species.response;

import lombok.Builder;

@Builder
public record FishSpecieResponseDTO(

        String commonName,
        String scientificName,
        String description
) {
}
