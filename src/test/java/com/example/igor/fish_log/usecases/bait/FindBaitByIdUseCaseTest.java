package com.example.igor.fish_log.usecases.bait;

import com.example.igor.fish_log.domain.dto.bait.response.BaitResponseDTO;
import com.example.igor.fish_log.domain.entities.Bait;
import com.example.igor.fish_log.exception.custom.NotFoundException;
import com.example.igor.fish_log.repository.BaitRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class FindBaitByIdUseCaseTest {

    private BaitRepository baitRepository;
    private FindBaitByIdUseCase findBaitByIdUseCase;

    @BeforeEach
    void setUp(){
        baitRepository = mock(BaitRepository.class);
        findBaitByIdUseCase = new FindBaitByIdUseCase(baitRepository);
    }

    @Test
    @DisplayName("Should Return BaitResponseDTO When Id Is Valid")
    void shouldReturnBaitWhenIdIsValid(){
        Long baitId = 1L;
        Bait bait = Bait.builder()
                .id(baitId)
                .name("Artificial Lure")
                .type("Topwater")
                .description("Lure description")
                .build();

        when(baitRepository.findById(baitId)).thenReturn(Optional.of(bait));

        // act
        BaitResponseDTO responseDTO = findBaitByIdUseCase.execute(baitId);

        // assert
        assertNotNull(responseDTO);
        assertEquals(baitId, responseDTO.id());
        assertEquals("Artificial Lure", responseDTO.name());
        assertEquals("Topwater", responseDTO.type());
        assertEquals("Lure description", responseDTO.description());

        verify(baitRepository, times(1)).findById(baitId);
    }

    @Test
    @DisplayName("Should Throw Exception When Bait Is Not Found")
    void shouldThrowNotFoundExceptionWhenBaitIsNotFound(){
        //arrange
        Long baitId = 1L;
        when(baitRepository.findById(baitId)).thenReturn(Optional.empty());

        //act
        NotFoundException exception = assertThrows(NotFoundException.class, () -> findBaitByIdUseCase.execute(baitId));

        //assert
        assertEquals("Bait Not Found", exception.getMessage());
        verify(baitRepository, times(1)).findById(baitId);
    }
}
