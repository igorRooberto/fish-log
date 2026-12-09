package com.example.igor.fish_log.application.usecases.fishing_trip;

import com.example.igor.fish_log.application.domain.entities.FishingTrip;
import com.example.igor.fish_log.application.repository.FishingTripRepository;
import com.example.igor.fish_log.authorization.domain.entities.User;
import com.example.igor.fish_log.shared.exception.custom.ForbiddenException;
import com.example.igor.fish_log.shared.exception.custom.NotFoundException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class DeleteFishingTripUseCaseTest {

    private FishingTripRepository fishingTripRepository;
    private DeleteFishingTripUseCase deleteFishingTripUseCase;

    @BeforeEach
    void setUp() {
        fishingTripRepository = mock(FishingTripRepository.class);
        deleteFishingTripUseCase = new DeleteFishingTripUseCase(fishingTripRepository);
    }

    @Test
    @DisplayName("Should Delete Fishing Trip Successfully")
    void shouldDeleteFishingTripSuccessfully(){
        //arrange
        User user = User.builder()
                .id(1L)
                .build();

        FishingTrip fishingTrip = FishingTrip.builder()
                .id(10L)
                .user(user)
                .build();

        when(fishingTripRepository.findById(10L)).thenReturn(Optional.of(fishingTrip));

        //act
        deleteFishingTripUseCase.execute(user.getId(), fishingTrip.getId());

        //assert
        verify(fishingTripRepository, times(1)).deleteById(fishingTrip.getId());
    }

    @Test
    @DisplayName("Should Throw NotFoundException When Fishing Trip Is Not Found")
    void shouldThrowNotFoundExceptionWhenFishingTripIsNotFound(){
        //arrange
        Long fishingTripId = 10L;
        Long userId = 1L;
        when(fishingTripRepository.findById(fishingTripId)).thenReturn(Optional.empty());

        //act
        NotFoundException notFoundException = assertThrows(NotFoundException.class,
                () -> deleteFishingTripUseCase.execute(userId, fishingTripId));

        //assert
        assertEquals("Fishing trip not found", notFoundException.getMessage());
        verify(fishingTripRepository, never()).deleteById(any(Long.class));
    }

    @Test
    @DisplayName("Should Not Delete Fishing Trip When User Is Not Owner")
    void shouldNotDeleteFishingTripWhenUserIsNotOwner(){
        //arrange
        Long fakeUserId = 2L;

        User user = User.builder()
                .id(1L)
                .build();

        FishingTrip fishingTrip = FishingTrip.builder()
                .id(10L)
                .user(user)
                .build();

        when(fishingTripRepository.findById(10L)).thenReturn(Optional.of(fishingTrip));

        //act
        ForbiddenException exception = assertThrows(ForbiddenException.class, () -> deleteFishingTripUseCase.execute(fakeUserId, 10L));

        //assert
        assertEquals("You do not have permission to delete this fishing trip", exception.getMessage());
        verify(fishingTripRepository, never()).deleteById(any(Long.class));
    }

}