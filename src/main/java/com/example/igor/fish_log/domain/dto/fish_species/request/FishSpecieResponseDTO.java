package com.example.igor.fish_log.domain.dto.fish_species.request;

import lombok.Builder;

@Builder
public record FishSpecieResponseDTO(

        String commonName,
        String scientificName,
        String description
) {
}
