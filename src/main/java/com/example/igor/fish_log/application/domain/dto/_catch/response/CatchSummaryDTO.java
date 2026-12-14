package com.example.igor.fish_log.application.domain.dto._catch.response;

import com.example.igor.fish_log.application.domain.dto.fish_species.response.FishSpecieSummaryDTO;
import lombok.Builder;

@Builder
public record CatchSummaryDTO(

        Long id,
        FishSpecieSummaryDTO fishSpecieSummaryDTO
) {
}
