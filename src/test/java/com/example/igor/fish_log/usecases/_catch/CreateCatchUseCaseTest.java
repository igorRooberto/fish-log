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

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

public class CreateCatchUseCaseTest {

    private CatchRepository catchRepository;
    private FishSpeciesRepository fishSpeciesRepository;
    private FishingTripRepository fishingTripRepository;
    private CreateCatchUseCase createCatchUseCase;

    @BeforeEach
    void setUp(){
        catchRepository = mock(CatchRepository.class);
        fishSpeciesRepository = mock(FishSpeciesRepository.class);
        fishingTripRepository = mock(FishingTripRepository.class);
        createCatchUseCase = new CreateCatchUseCase(catchRepository, fishSpeciesRepository, fishingTripRepository);
    }

    @Test
    @DisplayName("Should create a catch successfully and return its ID")
    void shouldCreateCatchSuccessfully() {
        Long speciesId = 1L;
        Long tripId = 2L;
        Long expectedCatchId = 1L;

        CatchRequestDTO requestDTO = mock(CatchRequestDTO.class);
        when(requestDTO.fishSpeciesId()).thenReturn(speciesId);
        when(requestDTO.fishingTripId()).thenReturn(tripId);

        FishSpecies fishSpecies = mock(FishSpecies.class);
        FishingTrip fishingTrip = mock(FishingTrip.class);
        Catch savedCatch = mock(Catch.class);

        when(fishSpeciesRepository.findById(speciesId)).thenReturn(Optional.of(fishSpecies));
        when(fishingTripRepository.findById(tripId)).thenReturn(Optional.of(fishingTrip));
        when(catchRepository.save(any(Catch.class))).thenReturn(savedCatch);
        when(savedCatch.getId()).thenReturn(expectedCatchId);

        Long resultId = createCatchUseCase.execute(requestDTO);

        assertEquals(expectedCatchId, resultId);
        verify(fishSpeciesRepository).findById(speciesId);
        verify(fishingTripRepository).findById(tripId);
        verify(catchRepository).save(any(Catch.class));
    }

    @Test
    @DisplayName("Should throw NotFoundException when FishSpecies is not found")
    void shouldThrowNotFoundWhenFishSpeciesDoesNotExist() {
        Long speciesId = 1L;
        CatchRequestDTO requestDTO = mock(CatchRequestDTO.class);
        when(requestDTO.fishSpeciesId()).thenReturn(speciesId);

        when(fishSpeciesRepository.findById(speciesId)).thenReturn(Optional.empty());

        NotFoundException exception = assertThrows(
                NotFoundException.class,
                () -> createCatchUseCase.execute(requestDTO)
        );

        assertEquals("Fish Species Not Found", exception.getMessage());
        verify(fishingTripRepository, never()).findById(any());
        verify(catchRepository, never()).save(any());
    }

    @Test
    @DisplayName("Should throw NotFoundException when FishingTrip is not found")
    void shouldThrowNotFoundWhenFishingTripDoesNotExist() {
        Long speciesId = 1L;
        Long tripId = 2L;

        CatchRequestDTO requestDTO = mock(CatchRequestDTO.class);
        when(requestDTO.fishSpeciesId()).thenReturn(speciesId);
        when(requestDTO.fishingTripId()).thenReturn(tripId);

        when(fishSpeciesRepository.findById(speciesId)).thenReturn(Optional.of(mock(FishSpecies.class)));
        when(fishingTripRepository.findById(tripId)).thenReturn(Optional.empty());

        NotFoundException exception = assertThrows(
                NotFoundException.class,
                () -> createCatchUseCase.execute(requestDTO)
        );

        assertEquals("Fishing Trip Not Found", exception.getMessage());
        verify(catchRepository, never()).save(any());
    }




}
