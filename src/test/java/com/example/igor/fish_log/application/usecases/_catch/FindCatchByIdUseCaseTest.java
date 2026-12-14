package com.example.igor.fish_log.application.usecases._catch;

import com.example.igor.fish_log.application.domain.dto._catch.response.CatchResponseDTO;
import com.example.igor.fish_log.application.domain.entities.Catch;
import com.example.igor.fish_log.application.domain.entities.FishSpecies;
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
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class FindCatchByIdUseCaseTest {

    private CatchRepository catchRepository;
    private FindCatchByIdUseCase findCatchByIdUseCase;

    @BeforeEach
    void setUp() {
        catchRepository = mock(CatchRepository.class);
        findCatchByIdUseCase = new FindCatchByIdUseCase(catchRepository);
    }

    @Test
    @DisplayName("Should Return CatchResponseDTO Successfully")
    void shouldReturnCatchResponseDTOSuccessfully(){
        //arrange
        Long userId = 1L;
        Long tripId = 10L;
        Long catchId = 15L;

        User user = User.builder()
                .id(userId)
                .build();

        FishSpecies fishSpecie = FishSpecies.builder()
                .id(1L)
                .commonName("Peacock Bass")
                .build();

        FishingTrip fishingTrip = FishingTrip.builder()
                .id(1L)
                .user(user)
                .location("Lake Corumba Fishing Trip")
                .build();

        Catch catchSaved = Catch.builder()
                .id(1L)
                .weight(new BigDecimal("3.45"))
                .length(new BigDecimal("52.00"))
                .caughtAt(LocalDateTime.of(2026, 12, 14, 14, 30))
                .notes("Caught near the rocks using a topwater lure.")
                .fishSpecies(fishSpecie)
                .fishingTrip(fishingTrip)
                .build();

        when(catchRepository.findByIdAndFishingTripIdWithDetails(catchId, tripId)).thenReturn(Optional.of(catchSaved));

        //act
        CatchResponseDTO responseDTO = findCatchByIdUseCase.execute(userId, tripId, catchId);

        //assert
        assertNotNull(responseDTO);
        assertEquals(catchSaved.getId(), responseDTO.id());
        assertEquals(catchSaved.getWeight(), responseDTO.weight());
        assertEquals(catchSaved.getLength(), responseDTO.length());
        assertEquals(catchSaved.getCaughtAt(), responseDTO.caughtAt());
        assertEquals(catchSaved.getNotes(), responseDTO.notes());

        assertNotNull(responseDTO.fishSpecie());
        assertEquals(fishSpecie.getId(), responseDTO.fishSpecie().id());
        assertEquals(fishSpecie.getCommonName(), responseDTO.fishSpecie().commonName());
    }

    @Test
    @DisplayName("Should Throw NotFoundException When Catch Is Not Found")
    void shouldThrowNotFoundExceptionWhenCatchIsNotFound(){
        //arrange
        Long userId = 1L;
        Long tripId = 10L;
        Long catchId = 15L;

        when(catchRepository.findByIdAndFishingTripIdWithDetails(catchId, tripId)).thenReturn(Optional.empty());

        //act
        NotFoundException exception = assertThrows(NotFoundException.class,
                () -> findCatchByIdUseCase.execute(userId, tripId, catchId));

        //assert
        assertEquals("Catch Not Found in Fishing Trip", exception.getMessage());
    }

    @Test
    @DisplayName("Should Throw ForbiddenException When User Is Not Owner")
    void shouldThrowForbiddenExceptionWhenUserIsNotOwner(){
        //arrange
        Long userId = 1L;
        Long ownerId = 2L;
        Long tripId = 10L;
        Long catchId = 15L;

        User user = User.builder()
                .id(ownerId)
                .build();

        FishSpecies fishSpecie = FishSpecies.builder()
                .id(1L)
                .commonName("Peacock Bass")
                .build();

        FishingTrip fishingTrip = FishingTrip.builder()
                .id(1L)
                .user(user)
                .location("Lake Corumba Fishing Trip")
                .build();

        Catch catchSaved = Catch.builder()
                .id(1L)
                .weight(new BigDecimal("3.45"))
                .length(new BigDecimal("52.00"))
                .caughtAt(LocalDateTime.of(2026, 12, 14, 14, 30))
                .notes("Caught near the rocks using a topwater lure.")
                .fishSpecies(fishSpecie)
                .fishingTrip(fishingTrip)
                .build();

        when(catchRepository.findByIdAndFishingTripIdWithDetails(catchId, tripId)).thenReturn(Optional.of(catchSaved));

        //act
        ForbiddenException exception = assertThrows(ForbiddenException.class,
                () -> findCatchByIdUseCase.execute(userId, tripId, catchId));

        //assert
        assertEquals("You do not have permission to view this catch", exception.getMessage());
    }
}