package com.example.igor.fish_log.application.usecases._catch;

import com.example.igor.fish_log.application.repository.CatchRepository;
import com.example.igor.fish_log.shared.exception.custom.ForbiddenException;
import com.example.igor.fish_log.shared.exception.custom.NotFoundException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

class DeleteCatchUseCaseTest {

    private CatchRepository catchRepository;
    private DeleteCatchUseCase deleteCatchUseCase;

    @BeforeEach
    void setUp() {
        catchRepository = mock(CatchRepository.class);
        deleteCatchUseCase = new DeleteCatchUseCase(catchRepository);
    }

    @Test
    @DisplayName("Should Delete Catch Successfully")
    void shouldDeleteCatchSuccessfully(){
        //arrange
        Long userId = 1L;
        Long catchId = 10L;

        when(catchRepository.existsById(catchId)).thenReturn(true);
        when(catchRepository.existsByIdAndFishingTripUserId(catchId, userId)).thenReturn(true);

        //act
        deleteCatchUseCase.execute(userId, catchId);

        //assert
        verify(catchRepository, times(1)).deleteById(catchId);
    }

    @Test
    @DisplayName("Should Throw Not Found Exception When Catch Is Not Found")
    void shouldThrowNotFoundExceptionWhenCatchIsNotFound(){
        //arrange
        Long userId = 1L;
        Long catchId = 10L;
        when(catchRepository.existsById(catchId)).thenReturn(false);

        //act
        NotFoundException exception = assertThrows(NotFoundException.class,
                () -> deleteCatchUseCase.execute(userId, catchId));

        //assert
        assertEquals("Catch Not Found", exception.getMessage());
        verify(catchRepository, never()).existsByIdAndFishingTripUserId(catchId, userId);
        verify(catchRepository, never()).deleteById(anyLong());
    }

    @Test
    @DisplayName("Should Throw Forbidden Exception When User Is Not Owner")
    void shouldThrowForbiddenExceptionWhenUserIsNotOwner(){
        //arrange
        Long userId = 1L;
        Long catchId = 10L;

        when(catchRepository.existsById(catchId)).thenReturn(true);
        when(catchRepository.existsByIdAndFishingTripUserId(catchId, userId)).thenReturn(false);

        //act
        ForbiddenException exception = assertThrows(ForbiddenException.class,
                () -> deleteCatchUseCase.execute(userId, catchId));

        //assert
        assertEquals("You do not have permission to delete this catch", exception.getMessage());
        verify(catchRepository, never()).deleteById(anyLong());
    }

}