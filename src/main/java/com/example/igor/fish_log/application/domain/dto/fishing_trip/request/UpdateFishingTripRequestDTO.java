package com.example.igor.fish_log.application.domain.dto.fishing_trip.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;

public record UpdateFishingTripRequestDTO(

        @NotNull(message = "Trip Date is Required")
        LocalDate tripDate,

        @NotBlank(message = "Location is required")
        String location,

        String notes

) {
}
