package com.example.igor.fish_log.application.usecases._catch;

import com.example.igor.fish_log.application.domain.entities.Catch;
import com.example.igor.fish_log.application.domain.entities.FishingTrip;
import com.example.igor.fish_log.application.repository.CatchRepository;
import com.example.igor.fish_log.authorization.domain.entities.User;
import com.example.igor.fish_log.shared.exception.custom.ForbiddenException;
import com.example.igor.fish_log.shared.exception.custom.NotFoundException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

class DeleteCatchUseCaseTest {

    private CatchRepository catchRepository;
    private DeleteCatchUseCase deleteCatchUseCase;

    @BeforeEach
    void setUp() {
        catchRepository = mock(CatchRepository.class);
        deleteCatchUseCase = new DeleteCatchUseCase(catchRepository);
    }

    @Test
    @DisplayName("Should Delete Catch Successfully")
    void shouldDeleteCatchSuccessfully(){
        //arrange
        Long userId = 1L;
        Long catchId = 10L;
        Long tripId = 11L;

        User user = User.builder()
                .id(userId)
                .build();

        FishingTrip fishingTrip = FishingTrip.builder()
                .id(1L)
                .user(user)
                .build();

        Catch catchSaved = Catch.builder()
                .id(1L)
                .fishingTrip(fishingTrip)
                .build();

        when(catchRepository.findByIdAndFishingTripId(catchId, tripId)).thenReturn(Optional.of(catchSaved));

        //act
        deleteCatchUseCase.execute(userId, tripId, catchId);

        //assert
        verify(catchRepository, times(1)).delete(catchSaved);
    }

    @Test
    @DisplayName("Should Throw Not Found Exception When Catch Is Not Found")
    void shouldThrowNotFoundExceptionWhenCatchIsNotFound(){
        //arrange
        Long userId = 1L;
        Long catchId = 10L;
        Long tripId = 11L;

        when(catchRepository.findByIdAndFishingTripId(catchId, tripId)).thenReturn(Optional.empty());

        //act
        NotFoundException exception = assertThrows(NotFoundException.class,
                () -> deleteCatchUseCase.execute(userId, tripId, catchId));

        //assert
        assertEquals("Catch Not Found in Fishing Trip", exception.getMessage());
        verify(catchRepository, never()).delete(any(Catch.class));
    }

    @Test
    @DisplayName("Should Throw Forbidden Exception When User Is Not Owner")
    void shouldThrowForbiddenExceptionWhenUserIsNotOwner(){
        //arrange
        Long userId = 1L;
        Long ownerId = 2L;
        Long catchId = 10L;
        Long tripId = 11L;

        User user = User.builder()
                .id(ownerId)
                .build();

        FishingTrip fishingTrip = FishingTrip.builder()
                .id(1L)
                .user(user)
                .build();

        Catch catchSaved = Catch.builder()
                .id(1L)
                .fishingTrip(fishingTrip)
                .build();

        when(catchRepository.findByIdAndFishingTripId(catchId, tripId)).thenReturn(Optional.of(catchSaved));

        //act
        ForbiddenException exception = assertThrows(ForbiddenException.class, () -> deleteCatchUseCase.execute(userId, tripId, catchId));

        //assert
        assertEquals("You do not have permission to delete this catch", exception.getMessage());
        verify(catchRepository, never()).delete(catchSaved);
    }

}