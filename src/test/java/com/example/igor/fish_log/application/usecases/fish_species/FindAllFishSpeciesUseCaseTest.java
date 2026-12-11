package com.example.igor.fish_log.application.usecases.fish_species;

import com.example.igor.fish_log.application.domain.dto.fish_species.response.FishSpecieSummaryDTO;
import com.example.igor.fish_log.application.domain.entities.FishSpecies;
import com.example.igor.fish_log.application.repository.FishSpeciesRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.data.domain.*;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class FindAllFishSpeciesUseCaseTest {

    private FishSpeciesRepository fishSpeciesRepository;
    private FindAllFishSpeciesUseCase findAllFishSpeciesUseCase;

    @BeforeEach
    void setUp() {
        fishSpeciesRepository = mock(FishSpeciesRepository.class);
        findAllFishSpeciesUseCase = new FindAllFishSpeciesUseCase(fishSpeciesRepository);
    }

    @Test
    @DisplayName("Should Return Page Of FishSpecieSummary DTO")
    void shouldReturnPageOfFishSpecieSummaryDTO(){
        //arrange
        Long fishSpecieId = 1L;
        int page = 0;
        int size = 10;

        FishSpecies fishSpecies = FishSpecies.builder()
                .id(fishSpecieId)
                .commonName("Tucunaré")
                .build();

        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by("id").ascending()
        );

        Page<FishSpecies> species = new PageImpl<>(
                List.of(fishSpecies),
                pageable,
                1
        );

        when(fishSpeciesRepository.findAll(pageable)).thenReturn(species);

        //act
        Page<FishSpecieSummaryDTO> result = findAllFishSpeciesUseCase.execute(page, size);

        //assert
        assertNotNull(result);
        assertEquals(1, result.getTotalElements());

        FishSpecieSummaryDTO summaryDTO = result.getContent().getFirst();

        assertEquals(fishSpecies.getId(), summaryDTO.id());
        assertEquals(fishSpecies.getCommonName(), summaryDTO.commonName());
    }

    @Test
    @DisplayName("Should Return Empty Page When Data Does Not Exist")
    void shouldReturnEmptyPageWhenDataDoesNotExist(){
        //arrange
        int page = 0;
        int size = 10;

        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by("id").ascending()
        );

        Page<FishSpecies> species = new PageImpl<>(
                List.of(),
                pageable,
                0
        );

        when(fishSpeciesRepository.findAll(pageable)).thenReturn(species);

        //act
        Page<FishSpecieSummaryDTO> result = findAllFishSpeciesUseCase.execute(page, size);

        //assert
        assertNotNull(result);
        assertEquals(0, result.getTotalElements());
    }
}