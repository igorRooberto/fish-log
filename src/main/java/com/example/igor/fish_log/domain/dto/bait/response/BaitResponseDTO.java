package com.example.igor.fish_log.domain.dto.bait.response;

import lombok.Builder;

@Builder
public record BaitResponseDTO(

        Long id,
        String name,
        String type,
        String description
) {
}
