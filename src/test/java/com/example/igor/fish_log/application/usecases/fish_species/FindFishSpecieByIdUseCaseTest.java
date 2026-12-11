package com.example.igor.fish_log.application.usecases.fish_species;

import com.example.igor.fish_log.application.domain.dto.fish_species.response.FishSpecieResponseDTO;
import com.example.igor.fish_log.application.domain.entities.FishSpecies;
import com.example.igor.fish_log.application.repository.FishSpeciesRepository;
import com.example.igor.fish_log.shared.exception.custom.NotFoundException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import java.util.Optional;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class FindFishSpecieByIdUseCaseTest {

    private FishSpeciesRepository fishSpeciesRepository;
    private FindFishSpecieByIdUseCase findFishSpecieByIdUseCase;

    @BeforeEach
    void setUp() {
        fishSpeciesRepository = mock(FishSpeciesRepository.class);
        findFishSpecieByIdUseCase = new FindFishSpecieByIdUseCase(fishSpeciesRepository);
    }

    @Test
    @DisplayName("Should Return FishSpecieResponseDTO When Id Is Valid")
    void shouldReturnFishSpecieResponseDTOWhenIdIsValid(){
        //arrange
        Long fishSpecieId = 10L;

        FishSpecies fishSpecies = FishSpecies.builder()
                .id(fishSpecieId)
                .commonName("Tucunaré")
                .scientificName("Cichla ocellaris")
                .description("Tucunaré refers to a group of South American peacock bass species in the genus Cichla (family Cichlidae)")
                .build();

        when(fishSpeciesRepository.findById(fishSpecieId)).thenReturn(Optional.of(fishSpecies));

        //act
        FishSpecieResponseDTO result = findFishSpecieByIdUseCase.execute(fishSpecieId);

        //assert
        assertNotNull(result);
        assertEquals(fishSpecies.getId(), result.id());
        assertEquals(fishSpecies.getCommonName(), result.commonName());
        assertEquals(fishSpecies.getScientificName(), result.scientificName());
        assertEquals(fishSpecies.getDescription(), result.description());
    }

    @Test
    @DisplayName("Should Throw NotFoundException When Fish Specie Is Not Found")
    void shouldThrowNotFoundExceptionWhenFishSpecieNotFound(){
        //arrange
        Long fishSpecieId = 10L;

        when(fishSpeciesRepository.findById(fishSpecieId)).thenReturn(Optional.empty());

        //act
        NotFoundException exception = assertThrows(NotFoundException.class,
                () -> findFishSpecieByIdUseCase.execute(fishSpecieId));

        //assert
        assertEquals("Fish species not found", exception.getMessage());
    }

}