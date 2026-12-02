package com.example.igor.fish_log.domain.dto._catch.response;

import java.math.BigDecimal;
import java.time.LocalDateTime;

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
