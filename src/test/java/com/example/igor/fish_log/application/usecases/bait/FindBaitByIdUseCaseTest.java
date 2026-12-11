package com.example.igor.fish_log.application.usecases.bait;

import com.example.igor.fish_log.application.domain.dto.bait.response.BaitResponseDTO;
import com.example.igor.fish_log.application.domain.entities.Bait;
import com.example.igor.fish_log.application.repository.BaitRepository;
import com.example.igor.fish_log.shared.exception.custom.NotFoundException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class FindBaitByIdUseCaseTest {

    private BaitRepository baitRepository;
    private FindBaitByIdUseCase findBaitByIdUseCase;

    @BeforeEach
    void setUp() {
        baitRepository = mock(BaitRepository.class);
        findBaitByIdUseCase = new FindBaitByIdUseCase(baitRepository);
    }

    @Test
    @DisplayName("Should Return BaitResponseDTO When Id Exists")
    void shouldReturnBaitResponseDTOWhenIdExists(){
        //arrange
        Long baitId = 1L;

        Bait bait = Bait.builder()
                .id(baitId)
                .name("Spinner")
                .type("Artificial")
                .description("Metal blade lure that spins to attract predatory fish")
                .build();

        when(baitRepository.findById(baitId)).thenReturn(Optional.of(bait));

        //act
        BaitResponseDTO result = findBaitByIdUseCase.execute(baitId);

        //assert
        assertNotNull(result);

        assertEquals(bait.getId(), result.id());
        assertEquals(bait.getName(), result.name());
        assertEquals(bait.getType(), result.type());
        assertEquals(bait.getDescription(), result.description());
    }

    @Test
    @DisplayName("Should Throw NotFoundException When Bait Is Not Found")
    void shouldThrowNotFoundExceptionWhenBaitIsNotFound(){
        //arrange
        Long baitId = 1L;
        when(baitRepository.findById(baitId)).thenReturn(Optional.empty());

        //act
        NotFoundException exception = assertThrows(NotFoundException.class,
                () -> findBaitByIdUseCase.execute(baitId));

        //assert
        assertEquals("Bait Not Found", exception.getMessage());
    }
}