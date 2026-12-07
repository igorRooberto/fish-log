package com.example.igor.fish_log.usecases._catch;

import com.example.igor.fish_log.domain.entities.Catch;
import com.example.igor.fish_log.repository.CatchRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.Optional;

import static org.mockito.Mockito.*;

public class DeleteCatchUseCaseTest {

    private CatchRepository catchRepository;
    private DeleteCatchUseCase deleteCatchUseCase;

    @BeforeEach
    void setUp() {
        catchRepository = mock(CatchRepository.class);
        deleteCatchUseCase = new DeleteCatchUseCase(catchRepository);
    }

    @Test
    @DisplayName("Should delete catch when ID exists")
    void shouldDeleteCatchWhenExists() {
        Long id = 1L;
        Catch fishCatch = mock(Catch.class);

        when(catchRepository.findById(id)).thenReturn(Optional.of(fishCatch));

        deleteCatchUseCase.execute(id);

        verify(catchRepository).findById(id);
        verify(catchRepository).deleteById(id);
    }

    @Test
    @DisplayName("Should do nothing when catch ID does not exist")
    void shouldDoNothingWhenCatchDoesNotExist() {
        Long id = 1L;

        when(catchRepository.findById(id)).thenReturn(Optional.empty());

        deleteCatchUseCase.execute(id);

        verify(catchRepository).findById(id);
        verify(catchRepository, never()).deleteById(any());
    }
}
