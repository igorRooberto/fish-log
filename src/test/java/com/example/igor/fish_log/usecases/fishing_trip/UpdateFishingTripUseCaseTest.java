package com.example.igor.fish_log.usecases.fishing_trip;

import com.example.igor.fish_log.repository.FishingTripRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.mockito.Mockito.mock;

public class UpdateFishingTripUseCaseTest {

    private FishingTripRepository fishingTripRepository;
    private UpdateFishingTripUseCase updateFishingTripUseCase;

    @BeforeEach
    void setUp(){
        fishingTripRepository = mock(FishingTripRepository.class);
        updateFishingTripUseCase = new UpdateFishingTripUseCase(fishingTripRepository);
    }

    @Test
    @DisplayName("Should Update Fishing Trip When Id And Request Are Valid")
    void shouldUpdateFishingTripWhenIdAndRequestAreValid(){

    }

    @Test
    @DisplayName("Should Throw UnprocessableEntityException When Start Date Time Is After End Date Time")
    void shouldThrowUnprocessableEntityExceptionWhenStartDateTimeIsAfterEndDateTime(){

    }

    @Test
    @DisplayName("Should Throw NotFoundException When Fishing Trip Is Not Found")
    void shouldThrowNotFoundExceptionWhenFishingTripIsNotFound(){

    }
}
