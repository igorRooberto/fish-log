package com.example.igor.fish_log.usecases.bait;

import com.example.igor.fish_log.repository.BaitRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.mockito.Mockito.mock;

public class UpdateBaitUseCaseTest {

    private BaitRepository baitRepository;
    private UpdateBaitUseCase updateBaitUseCase;

    @BeforeEach
    void setUp(){
        baitRepository = mock(BaitRepository.class);
        updateBaitUseCase = new UpdateBaitUseCase(baitRepository);
    }

    @Test
    @DisplayName("Should Update Bait When Id And Request Are Valid")
    void shouldUpdateBaitWhenIdAndRequestAreValid(){

    }

    @Test
    @DisplayName("Should Throw NotFoundException When Bait Is Not Found")
    void shouldThrowNotFoundExceptionWhenBaitIsNotFound() {

    }

    @Test
    @DisplayName("Should Throw Conflict Exception When Bait Name Already Exists")
    void shouldThrowConflictExceptionWhenBaitNameAlreadyExists(){

    }
}
