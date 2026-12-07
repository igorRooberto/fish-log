package com.example.igor.fish_log.usecases.fish_species;

import com.example.igor.fish_log.domain.entities.FishSpecies;
import com.example.igor.fish_log.repository.CatchRepository;
import com.example.igor.fish_log.repository.FishSpeciesRepository;
import com.example.igor.fish_log.usecases.fish_species.DeleteFishSpecieUseCase;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import java.util.Optional;

import static org.mockito.Mockito.*;

public class DeleteFishSpecieUseCaseTest {

    private FishSpeciesRepository fishSpeciesRepository;
    private CatchRepository catchRepository;
    private DeleteFishSpecieUseCase deleteFishSpecieUseCase;

    @BeforeEach
    void setUp(){
        fishSpeciesRepository = mock(FishSpeciesRepository.class);
        catchRepository = mock(CatchRepository.class);
        deleteFishSpecieUseCase = new DeleteFishSpecieUseCase(fishSpeciesRepository, catchRepository);
    }

    @Test
    @DisplayName("Should delete Fish Species Successfully")
    void shouldDeleteFishSpecieSuccessfully() {
        Long id = 1L;
        FishSpecies fishSpecies = mock(FishSpecies.class);

        when(fishSpeciesRepository.findById(id))
                .thenReturn(Optional.of(fishSpecies));

        deleteFishSpecieUseCase.execute(id);

        verify(fishSpeciesRepository).findById(id);
        verify(fishSpeciesRepository).delete(fishSpecies);
    }

    @Test
    @DisplayName("Should Not Delete Fish Species When Not Found")
    void shouldNotDeleteFishSpecieWhenNotFound() {
        Long id = 1L;
        when(fishSpeciesRepository.findById(id))
                .thenReturn(Optional.empty());

        deleteFishSpecieUseCase.execute(id);

        verify(fishSpeciesRepository).findById(id);
        verify(fishSpeciesRepository, never()).delete(any());
    }
}
