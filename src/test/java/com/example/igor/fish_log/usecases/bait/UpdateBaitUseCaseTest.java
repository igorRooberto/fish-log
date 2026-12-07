package com.example.igor.fish_log.usecases.bait;

import com.example.igor.fish_log.domain.dto.bait.request.BaitRequestDTO;
import com.example.igor.fish_log.domain.entities.Bait;
import com.example.igor.fish_log.exception.custom.ConflictException;
import com.example.igor.fish_log.exception.custom.NotFoundException;
import com.example.igor.fish_log.repository.BaitRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

public class UpdateBaitUseCaseTest {

    private BaitRepository baitRepository;
    private UpdateBaitUseCase updateBaitUseCase;
    private BaitRequestDTO baitRequestDTO;

    @BeforeEach
    void setUp(){
        baitRepository = mock(BaitRepository.class);
        updateBaitUseCase = new UpdateBaitUseCase(baitRepository);

        baitRequestDTO = new BaitRequestDTO(
                "Spinner Bait",
                "Lure",
                "Metal lure for freshwater fishing");
    }

    @Test
    @DisplayName("Should Update Bait When Id And Request Are Valid")
    void shouldUpdateBaitWhenIdAndRequestAreValid(){
        //arrange
        Long baitId = 1L;
        Bait bait = Bait.builder()
                .id(baitId)
                .name("Crankbait")
                .type("Plug")
                .description("Plastic diving lure for deep water")
                .build();

        when(baitRepository.findById(baitId)).thenReturn(Optional.of(bait));
        when(baitRepository.existsByNameAndIdNot(baitRequestDTO.name(), baitId)).thenReturn(false);

        //act
        updateBaitUseCase.execute(baitId, baitRequestDTO);

        //assert
        assertEquals(bait.getName(), baitRequestDTO.name());
        assertEquals(bait.getType(), baitRequestDTO.type());
        assertEquals(bait.getDescription(), baitRequestDTO.description());

        verify(baitRepository, times(1)).findById(baitId);
        verify(baitRepository, times(1)).existsByNameAndIdNot(baitRequestDTO.name(), baitId);
    }

    @Test
    @DisplayName("Should Throw NotFoundException When Bait Is Not Found")
    void shouldThrowNotFoundExceptionWhenBaitIsNotFound() {
        //arrange
        Long baitId = 1L;
        when(baitRepository.findById(baitId)).thenReturn(Optional.empty());

        //act
        NotFoundException exception = assertThrows(NotFoundException.class, () -> updateBaitUseCase.execute(baitId, baitRequestDTO)) ;

        //assert
        assertEquals("Bait Not Found", exception.getMessage());

        verify(baitRepository, times(1)).findById(baitId);
        verify(baitRepository, never()).existsByNameAndIdNot(baitRequestDTO.name(), baitId);
    }

    @Test
    @DisplayName("Should Throw Conflict Exception When Bait Name Already Exists")
    void shouldThrowConflictExceptionWhenBaitNameAlreadyExists(){
        //arrange
        Long baitId = 1L;
        Bait bait = Bait.builder()
                .id(baitId)
                .name("Crankbait")
                .type("Plug")
                .description("Plastic diving lure for deep water")
                .build();

        when(baitRepository.findById(baitId)).thenReturn(Optional.of(bait));
        when(baitRepository.existsByNameAndIdNot(baitRequestDTO.name(), baitId)).thenReturn(true);

        //act
        ConflictException exception = assertThrows(ConflictException.class, () -> updateBaitUseCase.execute(baitId, baitRequestDTO));

        //assert
        assertEquals("Bait already exists", exception.getMessage());

        verify(baitRepository, times(1)).findById(baitId);
        verify(baitRepository, times(1)).existsByNameAndIdNot(baitRequestDTO.name(), baitId);
    }
}
