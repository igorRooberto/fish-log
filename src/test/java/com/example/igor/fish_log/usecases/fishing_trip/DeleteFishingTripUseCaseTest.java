package com.example.igor.fish_log.usecases.fishing_trip;

import com.example.igor.fish_log.repository.FishingTripRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.mockito.Mockito.mock;

public class DeleteFishingTripUseCaseTest {

    private FishingTripRepository fishingTripRepository;
    private DeleteFishingTripUseCase deleteFishingTripUseCase;

    @BeforeEach
    void setUp(){
        fishingTripRepository = mock(FishingTripRepository.class);
        deleteFishingTripUseCase = new DeleteFishingTripUseCase(fishingTripRepository);
    }

    @Test
    @DisplayName("Should Delete Fishing Trip Successfully")
    void shouldDeleteFishingTripSuccessfully(){

    }

    @Test
    @DisplayName("Should Not Delete When Fishing Trip Does Not Exist")
    void shouldNotDeleteWhenFishingTripDoesNotExists(){

    }

}
