package com.example.igor.fish_log.application.usecases._catch;

import com.example.igor.fish_log.application.domain.dto._catch.request.UpdateCatchRequestDTO;
import com.example.igor.fish_log.application.domain.entities.Catch;
import com.example.igor.fish_log.application.domain.entities.FishSpecies;
import com.example.igor.fish_log.application.repository.CatchRepository;
import com.example.igor.fish_log.application.repository.FishSpeciesRepository;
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

class UpdateCatchUseCaseTest {

    private CatchRepository catchRepository;
    private FishSpeciesRepository fishSpeciesRepository;
    private UpdateCatchUseCase updateCatchUseCase;
    private UpdateCatchRequestDTO updateCatchRequestDTO;

    @BeforeEach
    void setUp() {
        catchRepository = mock(CatchRepository.class);
        fishSpeciesRepository = mock(FishSpeciesRepository.class);
        updateCatchUseCase = new UpdateCatchUseCase(catchRepository, fishSpeciesRepository);

        updateCatchRequestDTO = new UpdateCatchRequestDTO(
                new BigDecimal("2.50"),
                new BigDecimal("45.0"),
                LocalDateTime.now(),
                "Caught near the rocks",
                1L
        );
    }

    @Test
    @DisplayName("Should Update Catch Successfully")
    void shouldUpdateCatchSuccessfully(){
        //arrange
        Long userId = 1L;
        Long catchId = 1L;
        Long fishSpecieId = 1L;

        Catch catchSaved = Catch.builder()
                .id(catchId)
                .build();

        FishSpecies fishSpecie = FishSpecies.builder()
                .id(fishSpecieId)
                .build();

        when(catchRepository.findById(catchId)).thenReturn(Optional.of(catchSaved));
        when(catchRepository.existsByIdAndFishingTripUserId(catchId, userId)).thenReturn(true);
        when(fishSpeciesRepository.findById(updateCatchRequestDTO.fishSpeciesId())).thenReturn(Optional.of(fishSpecie));

        //act
        updateCatchUseCase.execute(userId, catchId, updateCatchRequestDTO);

        //assert
        assertEquals(updateCatchRequestDTO.weight(), catchSaved.getWeight());
        assertEquals(updateCatchRequestDTO.length(), catchSaved.getLength());
        assertEquals(updateCatchRequestDTO.caughtAt(), catchSaved.getCaughtAt());
        assertEquals(updateCatchRequestDTO.notes(), catchSaved.getNotes());
        assertEquals(updateCatchRequestDTO.fishSpeciesId(), catchSaved.getFishSpecies().getId());
    }

    @Test
    @DisplayName("Should Throw NotFoundException When Catch Is Not Found")
    void shouldThrowNotFoundExceptionWhenCatchIsNotFound(){
        //arrange
        Long userId = 1L;
        Long catchId = 1L;
        when(catchRepository.findById(catchId)).thenReturn(Optional.empty());

        //act
        NotFoundException exception = assertThrows(NotFoundException.class,
                () -> updateCatchUseCase.execute(userId, catchId, updateCatchRequestDTO));

        //assert
        assertEquals("Catch Not Found", exception.getMessage());
        verify(catchRepository, never()).existsByIdAndFishingTripUserId(anyLong(), anyLong());
        verify(fishSpeciesRepository, never()).findById(anyLong());
    }

    @Test
    @DisplayName("Should Throw ForbiddenException When User Is Not Owner")
    void shouldThrowForbiddenExceptionWhenUserIsNotOwner(){
        //arrange
        Long userId = 1L;
        Long catchId = 1L;
        Catch catchSaved = Catch.builder()
                .id(catchId)
                .build();

        when(catchRepository.findById(catchId)).thenReturn(Optional.of(catchSaved));
        when(catchRepository.existsByIdAndFishingTripUserId(catchId, userId)).thenReturn(false);

        //act
        ForbiddenException exception = assertThrows(ForbiddenException.class,
                () -> updateCatchUseCase.execute(userId, catchId, updateCatchRequestDTO));

        //assert
        assertEquals("You do not have permission to update this catch", exception.getMessage());
        verify(fishSpeciesRepository, never()).findById(anyLong());
    }

    @Test
    @DisplayName("Should Throw NotFoundException When Fish Specie Is Not Found")
    void shouldThrowNotFoundExceptionWhenFishSpecieIsNotFound(){
        //arrange
        Long userId = 1L;
        Long catchId = 1L;
        Long fishSpecieId = 10L;
        Catch catchSaved = Catch.builder()
                .id(catchId)
                .build();

        when(catchRepository.findById(catchId)).thenReturn(Optional.of(catchSaved));
        when(catchRepository.existsByIdAndFishingTripUserId(catchId, userId)).thenReturn(true);
        when(fishSpeciesRepository.findById(fishSpecieId)).thenReturn(Optional.empty());

        //act
        NotFoundException exception = assertThrows(NotFoundException.class,
                () -> updateCatchUseCase.execute(userId, catchId, updateCatchRequestDTO));

        //assert
        assertEquals("Fish Species Not Found", exception.getMessage());
    }

}