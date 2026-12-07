package com.example.igor.fish_log.usecases.fish_species;

import com.example.igor.fish_log.domain.dto.fish_species.response.FishSpecieResponseDTO;
import com.example.igor.fish_log.domain.entities.FishSpecies;
import com.example.igor.fish_log.exception.custom.NotFoundException;
import com.example.igor.fish_log.repository.FishSpeciesRepository;
import com.example.igor.fish_log.usecases.fish_species.FindFishSpecieByIdUseCase;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class FindFishSpecieByIdUseCaseTest {

    private FishSpeciesRepository fishSpeciesRepository;
    private FindFishSpecieByIdUseCase findFishSpecieByIdUseCase;

    @BeforeEach
    void setUp(){
        fishSpeciesRepository = mock(FishSpeciesRepository.class);
        findFishSpecieByIdUseCase = new FindFishSpecieByIdUseCase(fishSpeciesRepository);
    }

    @Test
    @DisplayName("Should Return Fish Specie By Id Successfully")
    void shouldReturnFishSpecieByIdSuccessfully() {
        Long id = 1L;

        FishSpecies fishSpecies = mock(FishSpecies.class);

        when(fishSpeciesRepository.findById(id))
                .thenReturn(Optional.of(fishSpecies));

        when(fishSpecies.getCommonName()).thenReturn("Tucunaré");
        when(fishSpecies.getScientificName()).thenReturn("Cichla ocellaris");
        when(fishSpecies.getDescription())
                .thenReturn("Freshwater predatory fish.");

        FishSpecieResponseDTO response = findFishSpecieByIdUseCase.execute(id);

        assertNotNull(response);
        assertEquals("Tucunaré", response.commonName());
        assertEquals("Cichla ocellaris", response.scientificName());
        assertEquals("Freshwater predatory fish.", response.description());

        verify(fishSpeciesRepository).findById(id);
    }

    @Test
    @DisplayName("Should Throw NotFoundException When Fish Species Not Found")
    void shouldThrowNotFoundExceptionWhenFishSpecieNotFound() {
        Long id = 1L;

        when(fishSpeciesRepository.findById(id))
                .thenReturn(Optional.empty());

        assertThrows(NotFoundException.class,
                () -> findFishSpecieByIdUseCase.execute(id));

        verify(fishSpeciesRepository).findById(id);
    }
}
