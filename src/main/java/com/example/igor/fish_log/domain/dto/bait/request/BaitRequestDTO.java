package com.example.igor.fish_log.domain.dto.bait.request;

import jakarta.validation.constraints.NotBlank;

public record BaitRequestDTO(

        @NotBlank(message = "Bait name is required")
        String name,

        @NotBlank(message = "Bait type is required")
        String type,

        @NotBlank(message = "Bait description is required")
        String description
) {
}
