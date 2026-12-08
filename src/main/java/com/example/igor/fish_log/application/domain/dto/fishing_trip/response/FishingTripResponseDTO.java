package com.example.igor.fish_log.application.domain.dto.fishing_trip.response;

import lombok.Builder;

import java.time.LocalDateTime;

@Builder
public record FishingTripResponseDTO(

        Long id,
        LocalDateTime startDateTime,
        LocalDateTime endDateTime,
        String location,
        String notes
) {
}
