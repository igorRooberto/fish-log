package com.example.igor.fish_log.application.domain.dto.fishing_trip.response;

import lombok.Builder;
import java.time.LocalDate;

@Builder
public record FishingTripSummaryDTO(

        Long id,
        LocalDate tripDate,
        String location
) {
}
