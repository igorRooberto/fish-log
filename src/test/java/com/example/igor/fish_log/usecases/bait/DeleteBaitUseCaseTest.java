package com.example.igor.fish_log.usecases.bait;

import com.example.igor.fish_log.domain.entities.Bait;
import com.example.igor.fish_log.repository.BaitRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import java.util.Optional;
import static org.mockito.Mockito.*;

public class DeleteBaitUseCaseTest {

    private BaitRepository baitRepository;
    private DeleteBaitUseCase deleteBaitUseCase;

    @BeforeEach
    void setUp(){
        baitRepository = mock(BaitRepository.class);
        deleteBaitUseCase = new DeleteBaitUseCase(baitRepository);
    }

    @Test
    @DisplayName("Should Delete Bait With Successfully")
    void shouldDeleteBaitWithSuccessfully(){
        //arrange
        Long baitId = 1L;
        Bait baitMocked = mock(Bait.class);

        when(baitRepository.findById(baitId)).thenReturn(Optional.of(baitMocked));

        //act
        deleteBaitUseCase.execute(baitId);

        //assert
        verify(baitRepository, times(1)).findById(baitId);
        verify(baitRepository, times(1)).deleteById(baitId);
    }

    @Test
    @DisplayName("Should Not Delete When Bait Is Not Found")
    void shouldNotDeleteWhenBaitIsNotFound(){
        //arrange
        Long baitId = 1L;
        when(baitRepository.findById(baitId)).thenReturn(Optional.empty());

        //act
        deleteBaitUseCase.execute(baitId);

        //assert
        verify(baitRepository, times(1)).findById(baitId);
        verify(baitRepository, never()).deleteById(any());
    }

}
