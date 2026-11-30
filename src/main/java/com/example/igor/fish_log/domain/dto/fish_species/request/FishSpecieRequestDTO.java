package com.example.igor.fish_log.domain.dto.fish_species.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;

public record FishSpecieRequestDTO(

        @NotBlank(message = "Common name is required")
        String commonName,

        @NotBlank(message = "Scientific Name is required")
        String scientificName,

        @NotBlank(message = "Species description is required")
        String description
) {
}
