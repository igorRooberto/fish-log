package com.example.igor.fish_log.usecases.bait;

import com.example.igor.fish_log.repository.BaitRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.mockito.Mockito.mock;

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

    }

    @Test
    @DisplayName("Should Not Delete When Bait Is Not Found")
    void shouldNotDeleteWhenBaitIsNotFound(){

    }

}
