package com.example.igor.fish_log.usecases._catch;

import com.example.igor.fish_log.domain.dto._catch.response.CatchResponseDTO;
import com.example.igor.fish_log.domain.entities.Catch;
import com.example.igor.fish_log.domain.entities.FishSpecies;
import com.example.igor.fish_log.domain.entities.FishingTrip;
import com.example.igor.fish_log.repository.CatchRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.data.domain.*;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class FindAllCatchesUseCaseTest {

    private CatchRepository catchRepository;
    private FindAllCatchesUseCase findAllCatchesUseCase;

    @BeforeEach
    void setUp() {
        catchRepository = mock(CatchRepository.class);
        findAllCatchesUseCase = new FindAllCatchesUseCase(catchRepository);
    }

    @Test
    @DisplayName("Should return a page of CatchResponseDTO sorted by id ascending")
    void shouldReturnPageOfCatches() {
        int page = 0;
        int size = 10;
        Pageable expectedPageable = PageRequest.of(page, size, Sort.by("id").ascending());

        Catch catchEntity = mock(Catch.class);
        when(catchEntity.getId()).thenReturn(1L);
        when(catchEntity.getFishSpecies()).thenReturn(mock(FishSpecies.class));
        when(catchEntity.getFishingTrip()).thenReturn(mock(FishingTrip.class));

        Page<Catch> catchPage = new PageImpl<>(List.of(catchEntity), expectedPageable, 1);

        when(catchRepository.findAll(expectedPageable)).thenReturn(catchPage);

        Page<CatchResponseDTO> result = findAllCatchesUseCase.execute(page, size);

        assertEquals(1, result.getTotalElements());
        assertNotNull(result.getContent().getFirst());
        verify(catchRepository).findAll(expectedPageable);
    }

    @Test
    @DisplayName("Should return an empty page when no catches exist")
    void shouldReturnEmptyPageWhenNoCatchesExist() {
        int page = 0;
        int size = 10;
        Pageable expectedPageable = PageRequest.of(page, size, Sort.by("id").ascending());

        when(catchRepository.findAll(expectedPageable)).thenReturn(Page.empty(expectedPageable));

        Page<CatchResponseDTO> result = findAllCatchesUseCase.execute(page, size);

        assertTrue(result.isEmpty());
        verify(catchRepository).findAll(expectedPageable);
    }
}
