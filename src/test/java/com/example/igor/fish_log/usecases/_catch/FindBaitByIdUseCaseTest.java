package com.example.igor.fish_log.usecases._catch;

import com.example.igor.fish_log.domain.dto._catch.response.CatchResponseDTO;
import com.example.igor.fish_log.domain.entities.Catch;
import com.example.igor.fish_log.domain.entities.FishSpecies;
import com.example.igor.fish_log.domain.entities.FishingTrip;
import com.example.igor.fish_log.exception.custom.NotFoundException;
import com.example.igor.fish_log.repository.CatchRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class FindBaitByIdUseCaseTest {

    private CatchRepository catchRepository;
    private FindCatchByIdUseCase findCatchByIdUseCase;

    @BeforeEach
    void setUp() {
        catchRepository = mock(CatchRepository.class);
        findCatchByIdUseCase = new FindCatchByIdUseCase(catchRepository);
    }

    @Test
    @DisplayName("Should return CatchResponseDTO when catch ID exists")
    void shouldReturnCatchWhenIdExists() {
        Long id = 1L;
        Catch catchEntity = mock(Catch.class);
        when(catchEntity.getId()).thenReturn(id);
        when(catchEntity.getFishSpecies()).thenReturn(mock(FishSpecies.class));
        when(catchEntity.getFishingTrip()).thenReturn(mock(FishingTrip.class));

        when(catchRepository.findById(id)).thenReturn(Optional.of(catchEntity));

        CatchResponseDTO result = findCatchByIdUseCase.execute(id);

        assertNotNull(result);
        verify(catchRepository).findById(id);
    }

    @Test
    @DisplayName("Should throw NotFoundException when catch ID does not exist")
    void shouldThrowNotFoundWhenIdDoesNotExist() {
        Long id = 1L;

        when(catchRepository.findById(id)).thenReturn(Optional.empty());

        NotFoundException exception = assertThrows(
                NotFoundException.class,
                () -> findCatchByIdUseCase.execute(id)
        );

        assertEquals("Catch Not Found", exception.getMessage());
        verify(catchRepository).findById(id);
    }
}
