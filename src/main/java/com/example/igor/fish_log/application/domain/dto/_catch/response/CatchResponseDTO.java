package com.example.igor.fish_log.application.domain.dto._catch.response;

import lombok.Builder;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Builder
public record CatchResponseDTO(

        Long id,
        BigDecimal weight,
        BigDecimal length,
        LocalDateTime caughtAt,
        String notes,
        Long fishingTripId,
        Long fishSpeciesId
) {
}
