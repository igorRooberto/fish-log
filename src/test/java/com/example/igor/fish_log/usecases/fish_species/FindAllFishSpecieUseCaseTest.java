package com.example.igor.fish_log.usecases.fish_species;

import com.example.igor.fish_log.domain.dto.fish_species.response.FishSpecieResponseDTO;
import com.example.igor.fish_log.domain.entities.FishSpecies;
import com.example.igor.fish_log.repository.FishSpeciesRepository;
import com.example.igor.fish_log.usecases.fish_species.FindAllFishSpecieUseCase;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.data.domain.*;
import java.util.List;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

public class FindAllFishSpecieUseCaseTest {

    private FishSpeciesRepository fishSpeciesRepository;
    private FindAllFishSpecieUseCase findAllFishSpecieUseCase;

    @BeforeEach
    void setUp(){
        fishSpeciesRepository = mock(FishSpeciesRepository.class);

        findAllFishSpecieUseCase = new FindAllFishSpecieUseCase(fishSpeciesRepository);
    }

    @Test
    @DisplayName("Should Return Page Of FishSpeciesResponseDTO")
    void shouldReturnPageOfFishSpeciesResponseDTO() {
        FishSpecies fishSpecies = mock(FishSpecies.class);

        when(fishSpecies.getCommonName()).thenReturn("Tucunaré");
        when(fishSpecies.getScientificName()).thenReturn("Cichla ocellaris");
        when(fishSpecies.getDescription()).thenReturn("Freshwater predatory fish.");

        Page<FishSpecies> fishSpeciesPage = new PageImpl<>(
                List.of(fishSpecies)
        );

        when(fishSpeciesRepository.findAll(any(Pageable.class)))
                .thenReturn(fishSpeciesPage);

        Page<FishSpecieResponseDTO> response = findAllFishSpecieUseCase.execute(0, 10);

        assertNotNull(response);
        assertEquals(1, response.getTotalElements());
        assertEquals(0, response.getNumber());
        assertEquals(1, response.getSize());

        FishSpecieResponseDTO dto = response.getContent().getFirst();

        assertEquals("Tucunaré", dto.commonName());
        assertEquals("Cichla ocellaris", dto.scientificName());
        assertEquals("Freshwater predatory fish.", dto.description());

        verify(fishSpeciesRepository).findAll(
                PageRequest.of(0, 10, Sort.by("id").ascending())
        );
    }

    @Test
    @DisplayName("Should Return Empty Page When Data Does Not Exist")
    void shouldReturnEmptyPageWhenDataDoesNotExist(){

    }


}
