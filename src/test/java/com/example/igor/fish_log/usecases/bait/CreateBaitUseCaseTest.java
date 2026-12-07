package com.example.igor.fish_log.usecases.bait;

import com.example.igor.fish_log.domain.dto.bait.request.BaitRequestDTO;
import com.example.igor.fish_log.domain.entities.Bait;
import com.example.igor.fish_log.exception.custom.ConflictException;
import com.example.igor.fish_log.mapper.BaitMapper;
import com.example.igor.fish_log.repository.BaitRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

class CreateBaitUseCaseTest {

    private BaitRepository baitRepository;
    private CreateBaitUseCase createBaitUseCase;
    private BaitRequestDTO baitRequestDTO;

    @BeforeEach
    void setUp() {
        baitRepository = mock(BaitRepository.class);
        createBaitUseCase = new CreateBaitUseCase(baitRepository);

        baitRequestDTO = new BaitRequestDTO(
                "Spinner Bait",
                "Lure",
                "Metal lure for freshwater fishing");
    }

    @Test
    @DisplayName("Should Create Bait SuccessFully")
    void shouldCreateBaitSuccessFully(){
        //arrange
        Bait baitSavedMock = mock(Bait.class);

        when(baitRepository.existsByName(baitRequestDTO.name())).thenReturn(false);
        when(baitRepository.save(any(Bait.class))).thenReturn(baitSavedMock);
        when(baitSavedMock.getId()).thenReturn(1L);

        //act
        Long resultId = createBaitUseCase.execute(baitRequestDTO);

        //assert
        assertEquals(resultId, baitSavedMock.getId());
        verify(baitRepository, times(1)).save(any(Bait.class));
    }

    @Test
    @DisplayName("Should Throw Conflict Exception When Name Already Exists")
    void shouldThrowConflictExceptionWhenNameAlreadyExists(){
        //arrange
        when(baitRepository.existsByName(baitRequestDTO.name())).thenReturn(true);

        //act
        ConflictException exception = assertThrows(ConflictException.class, () -> createBaitUseCase.execute(baitRequestDTO));

        //assert
        assertEquals("Bait already exists", exception.getMessage());
        verify(baitRepository, never()).save(any(Bait.class));
    }


}