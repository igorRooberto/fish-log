package com.example.igor.fish_log.application.domain.dto._catch.request;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.time.LocalDateTime;

public record CatchRequestDTO(

        @NotNull(message = "Weight is required")
        @DecimalMin(value = "0.0", inclusive = false,
                message = "Weight must be greater than zero")
        BigDecimal weight,

        @NotNull(message = "Length is required")
        @DecimalMin(value = "0.0", inclusive = false,
                message = "Length must be greater than zero")
        BigDecimal length,

        @NotNull(message = "Capture date and time is required")
        LocalDateTime caughtAt,

        String notes,

        @NotNull(message = "Fishing trip ID is required")
        Long fishingTripId,

        @NotNull(message = "Fish species ID is required")
        Long fishSpeciesId

) {
}
