package com.example.igor.fish_log.application.usecases.fishing_trip;

import com.example.igor.fish_log.application.domain.dto.fishing_trip.request.FishingTripRequestDTO;
import com.example.igor.fish_log.application.domain.entities.FishingTrip;
import com.example.igor.fish_log.application.repository.FishingTripRepository;
import com.example.igor.fish_log.authorization.domain.entities.User;
import com.example.igor.fish_log.shared.exception.custom.ForbiddenException;
import com.example.igor.fish_log.shared.exception.custom.NotFoundException;
import com.example.igor.fish_log.shared.exception.custom.UnprocessableEntityException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;
import static org.mockito.Mockito.never;

class UpdateFishingTripUseCaseTest {

    private FishingTripRepository fishingTripRepository;
    private UpdateFishingTripUseCase updateFishingTripUseCase;
    private FishingTripRequestDTO requestDTO;

    @BeforeEach
    void setUp() {
        fishingTripRepository = mock(FishingTripRepository.class);
        updateFishingTripUseCase = new UpdateFishingTripUseCase(fishingTripRepository);

        requestDTO = new FishingTripRequestDTO(
                LocalDateTime.of(2026, 12, 8, 6, 30),
                LocalDateTime.of(2026, 12, 8, 14, 0),
                "Lago Paranoá - Brasília, DF",
                "Pescaria matinal com foco em tucunaré utilizando iscas de superfície."
        );
    }

    @Test
    @DisplayName("Should Update Fishing Trip When Request Is Valid And User Is Owner")
    void shouldUpdateFishingTripWhenRequestIsValidAndUserIsOwner(){
        //arrange
        FishingTripRequestDTO updateRequestDto = new FishingTripRequestDTO(
                LocalDateTime.of(2026, 12, 10, 5, 0),
                LocalDateTime.of(2026, 12, 10, 11, 30),
                "Rio Araguaia - Barra do Garças, MT",
                "Pescaria matinal com foco em pirarara utilizando iscas naturais."
        );

        Long fishingTripId = 1L;
        Long userId = 1L;

        User user = User.builder()
                .id(userId)
                .build();
        FishingTrip fishingTrip = FishingTrip.builder()
                .id(fishingTripId)
                .startDateTime(requestDTO.startDateTime())
                .endDateTime(requestDTO.endDateTime())
                .location(requestDTO.location())
                .notes(requestDTO.notes())
                .user(user)
                .build();

        when(fishingTripRepository.findById(1L)).thenReturn(Optional.of(fishingTrip));

        //act
        updateFishingTripUseCase.execute(userId, fishingTripId, updateRequestDto);

        //assert
        assertEquals(fishingTrip.getStartDateTime(), updateRequestDto.startDateTime());
        assertEquals(fishingTrip.getEndDateTime(), updateRequestDto.endDateTime());
        assertEquals(fishingTrip.getLocation(), updateRequestDto.location());
        assertEquals(fishingTrip.getNotes(), updateRequestDto.notes());
    }

    @Test
    @DisplayName("Should Throw UnprocessableEntityException When Request Is Invalid")
    void shouldThrowUnprocessableEntityExceptionWhenRequestIsInvalid(){
        //arrange
        Long fishingTripId = 1L;
        Long userId = 1L;

        FishingTripRequestDTO startAfterEndRequest = new FishingTripRequestDTO(
                LocalDateTime.of(2026, 12, 8, 16, 0),
                LocalDateTime.of(2026, 12, 8, 10, 0),
                "Lago Paranoá - Brasília, DF",
                "Teste de validação de intervalo de datas"
        );

        //act
        UnprocessableEntityException exception = assertThrows(UnprocessableEntityException.class,
                () -> updateFishingTripUseCase.execute(userId,fishingTripId ,startAfterEndRequest));

        //assert
        assertEquals("End date and time must be after start date and time", exception.getMessage());
        verify(fishingTripRepository, never()).findById(any());
    }

    @Test
    @DisplayName("Should Throw NotFoundException When Fishing Trip Is Not Found")
    void shouldThrowNotFoundExceptionWhenFishingTripIsNotFound(){
        //arrange
        Long fishingTripId = 1L;
        Long userId = 1L;

        when(fishingTripRepository.findById(fishingTripId)).thenReturn(Optional.empty());

        //act
        NotFoundException exception = assertThrows(NotFoundException.class,
                () -> updateFishingTripUseCase.execute(userId,fishingTripId ,requestDTO));

        //assert
        assertEquals("Fishing Trip Not Found", exception.getMessage());
        verify(fishingTripRepository, times(1)).findById(any());
    }

    @Test
    @DisplayName("Should Throw ForbiddenException When User Is Not Owner")
    void shouldThrowForbiddenExceptionWhenUserIsNotOwner(){
        //arrange
        FishingTripRequestDTO updateRequestDto = new FishingTripRequestDTO(
                LocalDateTime.of(2026, 12, 10, 5, 0),
                LocalDateTime.of(2026, 12, 10, 11, 30),
                "Rio Araguaia - Barra do Garças, MT",
                "Pescaria matinal com foco em pirarara utilizando iscas naturais."
        );

        Long fakeUserId = 2L;
        Long fishingTripId = 1L;
        Long userId = 1L;

        User user = User.builder()
                .id(userId)
                .build();
        FishingTrip fishingTrip = FishingTrip.builder()
                .id(fishingTripId)
                .startDateTime(requestDTO.startDateTime())
                .endDateTime(requestDTO.endDateTime())
                .location(requestDTO.location())
                .notes(requestDTO.notes())
                .user(user)
                .build();

        when(fishingTripRepository.findById(1L)).thenReturn(Optional.of(fishingTrip));

        //act
        ForbiddenException exception = assertThrows(ForbiddenException.class,
                () -> updateFishingTripUseCase.execute(fakeUserId, fishingTripId, requestDTO));

        //assert
        assertEquals("You do not have permission to update this fishing trip", exception.getMessage());
        verify(fishingTripRepository, times(1)).findById(any());
    }

}