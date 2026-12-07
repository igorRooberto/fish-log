package com.example.igor.fish_log.usecases.fish_species;

import com.example.igor.fish_log.domain.dto.fish_species.request.FishSpecieRequestDTO;
import com.example.igor.fish_log.domain.entities.FishSpecies;
import com.example.igor.fish_log.exception.custom.NotFoundException;
import com.example.igor.fish_log.repository.FishSpeciesRepository;
import com.example.igor.fish_log.usecases.fish_species.UpdateFishSpecieUseCase;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

public class UpdateFishSpecieUseCaseTest {

    private FishSpeciesRepository fishSpeciesRepository;
    private UpdateFishSpecieUseCase updateFishSpecieUseCase;

    @BeforeEach
    void setUp(){
        fishSpeciesRepository = mock(FishSpeciesRepository.class);
        updateFishSpecieUseCase = new UpdateFishSpecieUseCase(fishSpeciesRepository);
    }

    @Test
    @DisplayName("Should Update Fish Specie Successfully")
    void shouldUpdateFishSpecieSuccessfully() {
        Long id = 1L;

        FishSpecies fishSpecies = mock(FishSpecies.class);

        FishSpecieRequestDTO request = new FishSpecieRequestDTO(
                "Tucunaré-Açu",
                "Cichla temensis",
                "Large freshwater predatory fish."
        );

        when(fishSpeciesRepository.findById(id))
                .thenReturn(Optional.of(fishSpecies));

        updateFishSpecieUseCase.execute(id, request);
    }

    @Test
    @DisplayName("Should Throw NotFoundException When Fish Specie Not Found")
    void shouldThrowNotFoundExceptionWhenFishSpecieNotFound() {
        Long id = 1L;

        FishSpecieRequestDTO request = new FishSpecieRequestDTO(
                "Tucunaré-Açu",
                "Cichla temensis",
                "Large freshwater predatory fish."
        );

        when(fishSpeciesRepository.findById(id))
                .thenReturn(Optional.empty());

        assertThrows(NotFoundException.class,
                () -> updateFishSpecieUseCase.execute(id, request));

        verify(fishSpeciesRepository, never()).save(any());
    }
}
