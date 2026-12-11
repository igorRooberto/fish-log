package com.example.igor.fish_log.application.usecases.bait;

import com.example.igor.fish_log.application.domain.dto.bait.response.BaitSummaryDTO;
import com.example.igor.fish_log.application.domain.entities.Bait;
import com.example.igor.fish_log.application.domain.entities.Catch;
import com.example.igor.fish_log.application.repository.BaitRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.data.domain.*;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class FindAllBaitsUseCaseTest {

    private BaitRepository baitRepository;
    private FindAllBaitsUseCase findAllBaitsUseCase;

    @BeforeEach
    void setUp() {
        baitRepository = mock(BaitRepository.class);
        findAllBaitsUseCase = new FindAllBaitsUseCase(baitRepository);
    }

    @Test
    @DisplayName("Should Return Successfully Page Of BaitSummaryDTO")
    void shouldReturnSuccessfullyPageOfBaitSummaryDTO(){
        //arrange
        int page = 0;
        int size = 10;

        Bait bait = Bait.builder()
                .id(1L)
                .name("Spinner")
                .build();

        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by("id").ascending()
        );

        Page<Bait> baits = new PageImpl<>(
                List.of(bait),
                pageable,
                1
        );

        when(baitRepository.findAll(pageable)).thenReturn(baits);

        //act
        Page<BaitSummaryDTO> result = findAllBaitsUseCase.execute(page, size);

        //assert
        assertNotNull(result);
        assertEquals(1, result.getTotalElements());

        BaitSummaryDTO baitSummaryDTO = result.getContent().getFirst();

        assertEquals(bait.getId(), baitSummaryDTO.id());
        assertEquals(bait.getName(), baitSummaryDTO.name());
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

        Page<Bait> baits = new PageImpl<>(
                List.of(),
                pageable,
                0
        );

        when(baitRepository.findAll(pageable)).thenReturn(baits);

        //act
        Page<BaitSummaryDTO> result = findAllBaitsUseCase.execute(page, size);

        //assert
        assertNotNull(result);
        assertEquals(0, result.getTotalElements());
    }
}