package com.example.igor.fish_log.usecases._catch;

import com.example.igor.fish_log.repository.CatchRepository;
import com.example.igor.fish_log.repository.FishSpeciesRepository;
import com.example.igor.fish_log.repository.FishingTripRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.mockito.Mockito.mock;

public class UpdateCatchUseCaseTest {

    private CatchRepository catchRepository;
    private FishSpeciesRepository fishSpeciesRepository;
    private FishingTripRepository fishingTripRepository;
    private UpdateCatchUseCase updateCatchUseCase;

    @BeforeEach
    void setUp() {
        catchRepository = mock(CatchRepository.class);
        fishSpeciesRepository = mock(FishSpeciesRepository.class);
        fishingTripRepository = mock(FishingTripRepository.class);
        updateCatchUseCase = new UpdateCatchUseCase(catchRepository, fishSpeciesRepository, fishingTripRepository);
    }

    @Test
    @DisplayName("Should Update Catch When Id And Request Are Valid")
    void shouldUpdateCatchWhenIdAndRequestAreValid(){

    }

    @Test
    @DisplayName("Should Throw Exception When Catch Is Not Found")
    void shouldThrowExceptionWhenCatchIsNotFound(){

    }

    @Test
    @DisplayName(("Should Throw Exception When Fish Species Is Not Found"))
    void shouldThrowExceptionWhenFishSpeciesIsNotFound(){

    }

    @Test
    @DisplayName(("Should Throw Exception When Fishing Trip Is Not Found"))
    void shouldThrowExceptionWhenFishingTripIsNotFound(){

    }


}
