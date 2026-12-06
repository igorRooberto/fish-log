package com.example.igor.fish_log.usecases.bait;

import com.example.igor.fish_log.repository.BaitRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.mockito.Mockito.mock;

class CreateBaitUseCaseTest {

    private BaitRepository baitRepository;
    private CreateBaitUseCase createBaitUseCase;

    @BeforeEach
    void setUp() {
        baitRepository = mock(BaitRepository.class);
        createBaitUseCase = new CreateBaitUseCase(baitRepository);
    }

    @Test
    @DisplayName("Should Create Bait SuccessFully")
    void shouldCreateBaitSuccessFully(){

    }

    @Test
    @DisplayName("Should Throw Conflict Exception When Name Already Exists")
    void shouldThrowConflictExceptionWhenNameAlreadyExists(){

    }


}