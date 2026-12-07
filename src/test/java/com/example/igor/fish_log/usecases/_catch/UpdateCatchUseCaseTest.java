package com.example.igor.fish_log.usecases._catch;

import com.example.igor.fish_log.domain.dto._catch.request.CatchRequestDTO;
import com.example.igor.fish_log.domain.entities.Catch;
import com.example.igor.fish_log.domain.entities.FishSpecies;
import com.example.igor.fish_log.domain.entities.FishingTrip;
import com.example.igor.fish_log.exception.custom.NotFoundException;
import com.example.igor.fish_log.repository.CatchRepository;
import com.example.igor.fish_log.repository.FishSpeciesRepository;
import com.example.igor.fish_log.repository.FishingTripRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

public class UpdateCatchUseCaseTest {

    private CatchRepository catchRepository;
    private FishSpeciesRepository fishSpeciesRepository;
    private FishingTripRepository fishingTripRepository;
    private UpdateCatchUseCase updateCatchUseCase;
    private CatchRequestDTO catchRequestDTO;

    Long catchId = 1L;
    Long fishSpecieId = 10L;
    Long fishingTripId = 3L;

    @BeforeEach
    void setUp() {
        catchRepository = mock(CatchRepository.class);
        fishSpeciesRepository = mock(FishSpeciesRepository.class);
        fishingTripRepository = mock(FishingTripRepository.class);
        updateCatchUseCase = new UpdateCatchUseCase(catchRepository, fishSpeciesRepository, fishingTripRepository);

        catchRequestDTO = new CatchRequestDTO(
                BigDecimal.valueOf(2.5),
                BigDecimal.valueOf(45.0),
                LocalDateTime.of(2026, 12, 7, 10, 0),
                "Caught near the river",
                fishingTripId,
                fishSpecieId);
    }

    @Test
    @DisplayName("Should Update Catch When Id And Request Are Valid")
    void shouldUpdateCatchWhenIdAndRequestAreValid(){
        //arrange
        Catch fishCatch = mock(Catch.class);
        FishSpecies fishSpecies = mock(FishSpecies.class);
        FishingTrip fishingTrip = mock(FishingTrip.class);

        when(catchRepository.findById(catchId)).thenReturn(Optional.of(fishCatch));
        when(fishSpeciesRepository.findById(fishSpecieId)).thenReturn(Optional.of(fishSpecies));
        when(fishingTripRepository.findById(fishingTripId)).thenReturn(Optional.of(fishingTrip));

        //act
        updateCatchUseCase.execute(catchId, catchRequestDTO);

        //assert
        verify(catchRepository, times(1)).findById(catchId);
        verify(fishSpeciesRepository, times(1)).findById(fishSpecieId);
        verify(fishingTripRepository, times(1)).findById(fishingTripId);

        verify(fishCatch, times(1)).updateCatch(
                BigDecimal.valueOf(2.5),
                BigDecimal.valueOf(45.0),
                LocalDateTime.of(2026, 12, 7, 10, 0),
                "Caught near the river",
                fishingTrip,
                fishSpecies);
    }

    @Test
    @DisplayName("Should Throw Exception When Catch Is Not Found")
    void shouldThrowExceptionWhenCatchIsNotFound(){

        //arrange
        when(catchRepository.findById(catchId)).thenReturn(Optional.empty());

        //act
        NotFoundException exception = assertThrows(NotFoundException.class, () -> updateCatchUseCase.execute(catchId, catchRequestDTO));

        //assert
        assertEquals("Catch Not Found", exception.getMessage());
        verify(catchRepository, times(1)).findById(catchId);
        verify(fishSpeciesRepository, never()).findById(fishSpecieId);
        verify(fishingTripRepository, never()).findById(fishingTripId);
    }

    @Test
    @DisplayName(("Should Throw Exception When Fish Species Is Not Found"))
    void shouldThrowExceptionWhenFishSpeciesIsNotFound(){
        //arrange
        Catch fishCatch = mock(Catch.class);

        when(catchRepository.findById(catchId)).thenReturn(Optional.of(fishCatch));
        when(fishSpeciesRepository.findById(fishSpecieId)).thenReturn(Optional.empty());

        //act
        NotFoundException exception = assertThrows(NotFoundException.class, () -> updateCatchUseCase.execute(catchId, catchRequestDTO));

        //assert
        assertEquals("Fish Species Not Found", exception.getMessage());
        verify(catchRepository, times(1)).findById(catchId);
        verify(fishSpeciesRepository, times(1)).findById(fishSpecieId);
        verify(fishingTripRepository, never()).findById(fishingTripId);
    }

    @Test
    @DisplayName(("Should Throw Exception When Fishing Trip Is Not Found"))
    void shouldThrowExceptionWhenFishingTripIsNotFound(){
        //arrange
        Catch fishCatch = mock(Catch.class);
        FishSpecies fishSpecies = mock(FishSpecies.class);

        when(catchRepository.findById(catchId)).thenReturn(Optional.of(fishCatch));
        when(fishSpeciesRepository.findById(fishSpecieId)).thenReturn(Optional.of(fishSpecies));
        when(fishingTripRepository.findById(fishingTripId)).thenReturn(Optional.empty());

        //act
        NotFoundException exception = assertThrows(NotFoundException.class, () -> updateCatchUseCase.execute(catchId, catchRequestDTO));

        //assert
        assertEquals("Fishing Trip Not Found", exception.getMessage());
        verify(catchRepository, times(1)).findById(catchId);
        verify(fishSpeciesRepository, times(1)).findById(fishSpecieId);
        verify(fishingTripRepository, times(1)).findById(fishingTripId);
    }


}
