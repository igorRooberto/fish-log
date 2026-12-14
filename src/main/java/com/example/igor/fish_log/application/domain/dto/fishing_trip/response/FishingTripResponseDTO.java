package com.example.igor.fish_log.application.domain.dto.fishing_trip.response;

import com.example.igor.fish_log.application.domain.dto._catch.response.CatchResponseDTO;
import com.example.igor.fish_log.application.domain.dto._catch.response.CatchSummaryDTO;
import lombok.Builder;
import java.time.LocalDateTime;
import java.util.List;

@Builder
public record FishingTripResponseDTO(

        Long id,
        LocalDateTime startDateTime,
        LocalDateTime endDateTime,
        String location,
        String notes,
        List<CatchSummaryDTO> catches
) {
}
