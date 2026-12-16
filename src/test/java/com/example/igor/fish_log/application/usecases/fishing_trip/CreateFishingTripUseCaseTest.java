package com.example.igor.fish_log.application.usecases.fishing_trip;

import com.example.igor.fish_log.application.domain.dto.fishing_trip.request.FishingTripRequestDTO;
import com.example.igor.fish_log.application.domain.entities.FishingTrip;
import com.example.igor.fish_log.application.repository.FishingTripRepository;
import com.example.igor.fish_log.authorization.domain.entities.User;
import com.example.igor.fish_log.authorization.repositories.UserRepository;
import com.example.igor.fish_log.shared.exception.custom.NotFoundException;
import com.example.igor.fish_log.shared.exception.custom.UnprocessableEntityException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import java.time.LocalDate;
import java.util.Optional;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

class CreateFishingTripUseCaseTest {

    private FishingTripRepository fishingTripRepository;
    private UserRepository userRepository;
    private CreateFishingTripUseCase createFishingTripUseCase;
    private FishingTripRequestDTO requestDTO;

    @BeforeEach
    void setUp() {
        fishingTripRepository = mock(FishingTripRepository.class);
        userRepository = mock(UserRepository.class);
        createFishingTripUseCase = new CreateFishingTripUseCase(fishingTripRepository, userRepository);

        requestDTO = new FishingTripRequestDTO(
                LocalDate.now(),
                "Lago Paranoá - Brasília, DF",
                "Pescaria matinal com foco em tucunaré utilizando iscas de superfície."
        );
    }

    @Test
    @DisplayName("Should Create Fishing Trip Successfully")
    void shouldCreateFishingTripSuccessfully(){
        //arrange
        Long fishingTripId = 1L;
        Long userId = 1L;
        User user = User.builder()
                .id(userId)
                .build();
        FishingTrip fishingTrip = FishingTrip.builder()
                .id(fishingTripId)
                .build();

        when(userRepository.findById(userId)).thenReturn(Optional.of(user));
        when(fishingTripRepository.save(any(FishingTrip.class))).thenReturn(fishingTrip);

        //act
        Long resultId = createFishingTripUseCase.execute(userId, requestDTO);

        //assert
        assertEquals(fishingTripId, resultId);
        verify(userRepository,times(1)).findById(any());
        verify(fishingTripRepository, times(1)).save(any());
    }

    @Test
    @DisplayName("Should Throw UnprocessableEntityException When TripDate Is In The Past")
    void shouldThrowUnprocessableEntityExceptionWhenTripDateIsInThePast(){
        //arrange
        Long userId = 1L;

        FishingTripRequestDTO tripDateInPast = new FishingTripRequestDTO(
                LocalDate.of(2026, 12, 8),
                "Lago Paranoá - Brasília, DF",
                "Teste de validação de intervalo de datas"
        );

        //act
        UnprocessableEntityException exception = assertThrows(UnprocessableEntityException.class,
                () -> createFishingTripUseCase.execute(userId, tripDateInPast));

        //assert
        assertEquals("Trip date cannot be in the past", exception.getMessage());
        verify(userRepository, never()).findById(any());
        verify(fishingTripRepository, never()).save(any());
    }

    @Test
    @DisplayName("Should Throw NotFoundException When User Is Not Found")
    void shouldThrowNotFoundExceptionWhenUserIsNotFound(){
        //arrange
        Long userId = 1L;
        when(userRepository.findById(userId)).thenReturn(Optional.empty());

        //act
        NotFoundException exception = assertThrows(NotFoundException.class,
                () -> createFishingTripUseCase.execute(userId, requestDTO));

        //assert
        assertEquals("User not found", exception.getMessage());
        verify(userRepository, times(1)).findById(any());
        verify(fishingTripRepository, never()).save(any());
    }

}