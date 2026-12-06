package com.example.igor.fish_log.usecases.bait;

import com.example.igor.fish_log.repository.BaitRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.mockito.Mockito.mock;

public class FindAllBaitsUseCaseTest {

    private BaitRepository baitRepository;
    private FindAllBaitsUseCase findAllBaitsUseCase;

    @BeforeEach
    void setUp(){
        baitRepository = mock(BaitRepository.class);
        findAllBaitsUseCase = new FindAllBaitsUseCase(baitRepository);
    }

    @Test
    @DisplayName("Should Return Page Of BaitResponseDto When Input is Valid, sorted ascending by Id")
    void shouldReturnPageOfBaitsWhenInputIsValid(){

    }

    @Test
    @DisplayName("Should Return Empty Page When No Baits Exists")
    void shouldReturnEmptyPageWhenNoBaitExists(){

    }
}
