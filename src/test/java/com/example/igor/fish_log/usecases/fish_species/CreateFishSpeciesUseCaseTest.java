package com.example.igor.fish_log.usecases.fish_species;

import com.example.igor.fish_log.domain.dto.fish_species.request.FishSpecieRequestDTO;
import com.example.igor.fish_log.domain.entities.FishSpecies;
import com.example.igor.fish_log.exception.custom.ConflictException;
import com.example.igor.fish_log.repository.FishSpeciesRepository;
import com.example.igor.fish_log.usecases.fish_species.CreateFishSpeciesUseCase;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

public class CreateFishSpeciesUseCaseTest {

    private FishSpeciesRepository fishSpeciesRepository;
    private CreateFishSpeciesUseCase createFishSpeciesUseCase;

    @BeforeEach
    void setUp(){
        fishSpeciesRepository = mock(FishSpeciesRepository.class);
        createFishSpeciesUseCase = new CreateFishSpeciesUseCase(fishSpeciesRepository);
    }

    @Test
    @DisplayName("Should create fish species successfully")
    void shouldCreateFishSpeciesSuccessfully() {
        FishSpecieRequestDTO requestDTO = new FishSpecieRequestDTO(
                "Tilapia",
                "Oreochromis niloticus",
                "Freshwater fish"
        );

        FishSpecies fishSpeciesSaved = FishSpecies.builder()
                .id(1L)
                .build();

        when(fishSpeciesRepository.existsByCommonName(requestDTO.commonName())).thenReturn(false);
        when(fishSpeciesRepository.existsByScientificName(requestDTO.scientificName())).thenReturn(false);
        when(fishSpeciesRepository.save(any(FishSpecies.class))).thenReturn(fishSpeciesSaved);

        Long result = createFishSpeciesUseCase.execute(requestDTO);

        assertEquals(1L, result);

        verify(fishSpeciesRepository, times(1)).existsByCommonName(requestDTO.commonName());
        verify(fishSpeciesRepository, times(1)).existsByScientificName(requestDTO.scientificName());
        verify(fishSpeciesRepository).save(any(FishSpecies.class));
    }

    @Test
    @DisplayName("Should throw ConflictException when common name already exists")
    void shouldThrowConflictExceptionWhenCommonNameAlreadyExists() {

        FishSpecieRequestDTO requestDTO = new FishSpecieRequestDTO(
                "Tilapia",
                "Oreochromis niloticus",
                "Freshwater fish"
        );

        when(fishSpeciesRepository.existsByCommonName(requestDTO.commonName())).thenReturn(true);

        ConflictException exception = assertThrows(
                ConflictException.class,
                () -> createFishSpeciesUseCase.execute(requestDTO)
        );

        assertEquals("A fish species with the common name already exists", exception.getMessage());

        verify(fishSpeciesRepository, times(1)).existsByCommonName(requestDTO.commonName());
        verify(fishSpeciesRepository, never()).save(any(FishSpecies.class));
    }

    @Test
    @DisplayName("Should Throw Conflict Exception When Scientific Name Already Exists")
    void shouldThrowConflictExceptionWhenScientificNameAlreadyExists(){

        FishSpecieRequestDTO requestDTO = new FishSpecieRequestDTO(
                "Tilapia",
                "Oreochromis niloticus",
                "Freshwater fish"
        );

        when(fishSpeciesRepository.existsByCommonName(requestDTO.commonName())).thenReturn(false);
        when(fishSpeciesRepository.existsByScientificName(requestDTO.scientificName())).thenReturn(true);

        ConflictException exception = assertThrows(
                ConflictException.class,
                () -> createFishSpeciesUseCase.execute(requestDTO)
        );

        assertEquals("A fish species with the scientific name already exists", exception.getMessage());

        verify(fishSpeciesRepository, times(1)).existsByCommonName(requestDTO.commonName());
        verify(fishSpeciesRepository, times(1)).existsByScientificName(requestDTO.scientificName());
        verify(fishSpeciesRepository, never()).save(any(FishSpecies.class));
    }
}


