package com.example.igor.fish_log.usecases.fishing_trip;

import com.example.igor.fish_log.repository.FishingTripRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.mockito.Mockito.mock;

public class FindFishingTripByIdUseCaseTest {

    private FishingTripRepository fishingTripRepository;
    private FindFishingTripByIdUseCase findFishingTripByIdUseCase;

    @BeforeEach
    void setUp(){
        fishingTripRepository = mock(FishingTripRepository.class);
        findFishingTripByIdUseCase = new FindFishingTripByIdUseCase(fishingTripRepository);
    }

    @Test
    @DisplayName("Should Return FishingTripResponseDTO When Id Is Valid")
    void shouldReturnFishingTripResponseDTOWhenIdIsValid(){

    }

    @Test
    @DisplayName("Should Throw NotFoundException When Fishing Trip Is Not Found")
    void shouldThrowNotFoundExceptionWhenFishingTripIsNotFound(){

    }

}
