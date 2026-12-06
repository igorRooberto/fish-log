package com.example.igor.fish_log.usecases.fishing_trip;

import com.example.igor.fish_log.repository.FishingTripRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.mockito.Mockito.mock;

public class FindAllFishingTripsUseCaseTest {

    private FishingTripRepository fishingTripRepository;
    private FindAllFishingTripsUseCase findAllFishingTripsUseCase;

    @BeforeEach
    void setUp(){
        fishingTripRepository = mock(FishingTripRepository.class);
        findAllFishingTripsUseCase = new FindAllFishingTripsUseCase(fishingTripRepository);
    }

    @Test
    @DisplayName("Should Return Page Of FishingTripResponseDTO")
    void shouldReturnPageOfFishingTripResponseDTO(){

    }

    @Test
    @DisplayName("Should Return Empty Page When Data Does Not Exist")
    void shouldReturnEmptyPageWhenDataDoesNotExist(){

    }
}
