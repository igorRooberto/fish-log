package com.example.igor.fish_log.usecases.fishing_trip;

import com.example.igor.fish_log.repository.FishingTripRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.mockito.Mockito.mock;

public class CreateFishingTripUseCaseTest {

    private FishingTripRepository fishingTripRepository;
    private CreateFishingTripUseCase createFishingTripUseCase;

    @BeforeEach
    void setUp(){
        fishingTripRepository = mock(FishingTripRepository.class);
        createFishingTripUseCase = new CreateFishingTripUseCase(fishingTripRepository);
    }

    @Test
    @DisplayName("Should Create Fishing Trip Successfully")
    void shouldCreateFishingTripSuccessfully(){

    }

    @Test
    @DisplayName("Should Throw Unprocessable Exception When Start Date Time Is After End Date Time")
    void shouldThrowUnprocessableEntityExceptionWhenEndDateTimeIsBeforeStartDateTime(){

    }
}
