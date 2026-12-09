package com.example.igor.fish_log.application.usecases.fishing_trip;

import com.example.igor.fish_log.application.domain.dto.fishing_trip.response.FishingTripSummaryDTO;
import com.example.igor.fish_log.application.domain.entities.FishingTrip;
import com.example.igor.fish_log.application.repository.FishingTripRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.data.domain.*;

import java.time.LocalDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class FindAllFishingTripUseCaseTest {

    private FishingTripRepository fishingTripRepository;
    private FindAllFishingTripUseCase findAllFishingTripUseCase;

    @BeforeEach
    void setUp() {
        fishingTripRepository = mock(FishingTripRepository.class);
        findAllFishingTripUseCase = new FindAllFishingTripUseCase(fishingTripRepository);
    }

    @Test
    @DisplayName("Should return a page of FishingTripSummaryDTO successfully")
    void shouldReturnPageOfFishingTripSummaryDTOSuccessfully() {
        //arrange
        Long userId = 1L;
        int page = 0;
        int size = 10;

        FishingTrip fishingTrip = FishingTrip.builder()
                .id(1L)
                .startDateTime(LocalDateTime.of(2026, 12, 10, 5, 0))
                .endDateTime(LocalDateTime.of(2026, 12, 10, 11, 30))
                .location("Rio Araguaia - Barra do Garças, MT")
                .build();

        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by("startDateTime").descending()
        );

        Page<FishingTrip> fishingTrips = new PageImpl<>(
                List.of(fishingTrip),
                pageable,
                1
        );

        when(fishingTripRepository.findByUser_Id(userId, pageable)).thenReturn(fishingTrips);

        //act
        Page<FishingTripSummaryDTO> result = findAllFishingTripUseCase.execute(userId, page, size);

        //assert
        assertNotNull(result);
        assertEquals(1, result.getTotalElements());

        FishingTripSummaryDTO dto = result.getContent().getFirst();

        assertEquals(fishingTrip.getId(), dto.id());
        assertEquals(fishingTrip.getStartDateTime(), dto.startDateTime());
        assertEquals(fishingTrip.getEndDateTime(), dto.endDateTime());
        assertEquals(fishingTrip.getLocation(), dto.location());
    }

    @Test
    @DisplayName("Should return an empty page when no data exists")
    void shouldReturnEmptyPageWhenNoDataExists() {
        //arrange
        Long userId = 1L;
        int page = 0;
        int size = 10;

        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by("startDateTime").descending()
        );

        Page<FishingTrip> fishingTrips = new PageImpl<>(
                List.of(),
                pageable,
                0
        );

        when(fishingTripRepository.findByUser_Id(userId, pageable)).thenReturn(fishingTrips);

        //act
        Page<FishingTripSummaryDTO> result = findAllFishingTripUseCase.execute(userId, page, size);

        //assert
        assertNotNull(result);
        assertEquals(0, result.getTotalElements());
    }

}