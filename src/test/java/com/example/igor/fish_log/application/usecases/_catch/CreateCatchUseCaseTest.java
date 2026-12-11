package com.example.igor.fish_log.application.usecases._catch;

import com.example.igor.fish_log.application.domain.dto._catch.request.CatchRequestDTO;
import com.example.igor.fish_log.application.domain.entities.Catch;
import com.example.igor.fish_log.application.domain.entities.FishSpecies;
import com.example.igor.fish_log.application.domain.entities.FishingTrip;
import com.example.igor.fish_log.application.repository.CatchRepository;
import com.example.igor.fish_log.application.repository.FishSpeciesRepository;
import com.example.igor.fish_log.application.repository.FishingTripRepository;
import com.example.igor.fish_log.authorization.domain.entities.User;
import com.example.igor.fish_log.shared.exception.custom.ForbiddenException;
import com.example.igor.fish_log.shared.exception.custom.NotFoundException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

class CreateCatchUseCaseTest {

    private CatchRepository catchRepository;
    private FishSpeciesRepository fishSpeciesRepository;
    private FishingTripRepository fishingTripRepository;
    private CreateCatchUseCase createCatchUseCase;
    private CatchRequestDTO validCatchRequest;

    @BeforeEach
    void setUp() {
        catchRepository = mock(CatchRepository.class);
        fishSpeciesRepository = mock(FishSpeciesRepository.class);
        fishingTripRepository = mock(FishingTripRepository.class);

        createCatchUseCase = new CreateCatchUseCase(catchRepository, fishSpeciesRepository, fishingTripRepository);

        validCatchRequest = new CatchRequestDTO(
                new BigDecimal("4.75"),
                new BigDecimal("62.5"),
                LocalDateTime.of(2026, 12, 10, 7, 45),
                "Caught near the northern pier using a topwater lure.",
                101L,
                12L);
    }


    @Test
    @DisplayName("Should Create Catch Successfully")
    void shouldCreateCatchSuccessfully(){
        //arrange
        Long userId = 1L;
        User user = User.builder()
                .id(userId)
                .build();

        FishSpecies fishSpecies = FishSpecies.builder()
                .id(12L)
                .build();

        FishingTrip fishingTrip = FishingTrip.builder()
                .id(101L)
                .user(user)
                .build();

        Catch catchSaved = Catch.builder()
                .id(1L)
                .build();

        when(fishSpeciesRepository.findById(12L)).thenReturn(Optional.of(fishSpecies));
        when(fishingTripRepository.findById(101L)).thenReturn(Optional.of(fishingTrip));
        when(catchRepository.save(any(Catch.class))).thenReturn(catchSaved);

        //act
        Long result = createCatchUseCase.execute(userId, validCatchRequest);

        //assert
        assertNotNull(result);
        assertEquals(1L, result);
        verify(catchRepository, times(1)).save(any(Catch.class));
    }

    @Test
    @DisplayName("Should Throw NotFoundException When Fish Specie Is Not Found")
    void shouldThrowNotFoundExceptionWhenFishSpecieIsNotFound(){
        //arrange
        Long userId = 1L;
        Long fishSpeciesId = 101L;
        when(fishSpeciesRepository.findById(fishSpeciesId)).thenReturn(Optional.empty());

        //act
        NotFoundException exception = assertThrows(NotFoundException.class,
                () -> createCatchUseCase.execute(userId, validCatchRequest));

        //assert
        assertEquals("Fish Species Not Found", exception.getMessage());
        verify(fishingTripRepository, never()).findById(anyLong());
        verify(catchRepository, never()).save(any(Catch.class));
    }

    @Test
    @DisplayName("Should Throw NotFoundException When Fishing Trip Is Not Found")
    void shouldThrowNotFoundExceptionWhenFishingTripIsNotFound(){
        //arrange
        Long userId = 1L;
        Long fishingTripId = 101L;

        FishSpecies fishSpecies = FishSpecies.builder()
                .id(12L)
                .build();

        when(fishSpeciesRepository.findById(12L)).thenReturn(Optional.of(fishSpecies));
        when(fishingTripRepository.findById(fishingTripId)).thenReturn(Optional.empty());

        //act
        NotFoundException exception = assertThrows(NotFoundException.class,
                () -> createCatchUseCase.execute(userId, validCatchRequest));

        //assert
        assertEquals("Fishing Trip Not Found", exception.getMessage());
        verify(catchRepository, never()).save(any(Catch.class));
    }

    @Test
    @DisplayName("Should Throw ForbiddenException When User Does Not Own Fishing Trip")
    void shouldThrowForbiddenExceptionWhenUserDoesNotOwnFishingTrip(){
        //arrange
        Long userId = 1L;
        Long fakeUserId = 2L;

        User user = User.builder()
                .id(userId)
                .build();

        FishSpecies fishSpecies = FishSpecies.builder()
                .id(12L)
                .build();

        FishingTrip fishingTrip = FishingTrip.builder()
                .id(101L)
                .user(user)
                .build();

        when(fishSpeciesRepository.findById(12L)).thenReturn(Optional.of(fishSpecies));
        when(fishingTripRepository.findById(101L)).thenReturn(Optional.of(fishingTrip));

        //act
        ForbiddenException exception = assertThrows(ForbiddenException.class, () -> createCatchUseCase.execute(fakeUserId, validCatchRequest));

        //assert
        assertEquals("You do not have permission to add a catch to this fishing trip", exception.getMessage());
        verify(catchRepository, never()).save(any(Catch.class));
    }
}