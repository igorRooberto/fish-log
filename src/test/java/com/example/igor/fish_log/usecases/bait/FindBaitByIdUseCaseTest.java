package com.example.igor.fish_log.usecases.bait;

import com.example.igor.fish_log.repository.BaitRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.mockito.Mockito.mock;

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

    }

    @Test
    @DisplayName("Should Throw Exception When Bait Is Not Found")
    void shouldThrowNotFoundExceptionWhenBaitIsNotFound(){

    }
}
