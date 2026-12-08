package com.example.igor.fish_log.application.domain.dto.fishing_trip.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDateTime;

public record FishingTripRequestDTO(

        @NotNull(message = "Start date and time is required")
        LocalDateTime startDateTime,

        @NotNull(message = "End date and time is required")
        LocalDateTime endDateTime,

        @NotBlank(message = "Location is required")
        String location,

        String notes
) {
}
