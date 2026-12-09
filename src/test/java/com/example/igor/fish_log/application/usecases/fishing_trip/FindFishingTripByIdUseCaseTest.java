package com.example.igor.fish_log.application.usecases.fishing_trip;

import com.example.igor.fish_log.application.domain.dto._catch.response.CatchResponseDTO;
import com.example.igor.fish_log.application.domain.dto.fishing_trip.response.FishingTripResponseDTO;
import com.example.igor.fish_log.application.domain.entities.Catch;
import com.example.igor.fish_log.application.domain.entities.FishSpecies;
import com.example.igor.fish_log.application.domain.entities.FishingTrip;
import com.example.igor.fish_log.application.repository.FishingTripRepository;
import com.example.igor.fish_log.authorization.domain.entities.User;
import com.example.igor.fish_log.shared.exception.custom.ForbiddenException;
import com.example.igor.fish_log.shared.exception.custom.NotFoundException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class FindFishingTripByIdUseCaseTest {

    private FishingTripRepository fishingTripRepository;
    private FindFishingTripByIdUseCase findFishingTripByIdUseCase;

    @BeforeEach
    void setUp() {
        fishingTripRepository = mock(FishingTripRepository.class);
        findFishingTripByIdUseCase = new FindFishingTripByIdUseCase(fishingTripRepository);
    }

    @Test
    @DisplayName("Should Return FishingTripResponseDTO When Trip Belongs To user")
    void shouldReturnFishingTripResponseDTOWhenTripBelongsToUser() {
        Long userId = 1L;
        Long fishingTripId = 10L;

        LocalDateTime startDateTime = LocalDateTime.of(2026, 12, 8, 6, 0);
        LocalDateTime endDateTime = LocalDateTime.of(2026, 12, 8, 11, 30);
        LocalDateTime caughtAt = LocalDateTime.of(2026, 12, 8, 8, 15);

        User user = User.builder()
                .id(userId)
                .build();

        FishSpecies species = FishSpecies.builder()
                .id(5L)
                .commonName("Tucunaré")
                .scientificName("Cichla sp.")
                .description("Peixe predador de água doce")
                .build();

        Catch catchItem = Catch.builder()
                .id(100L)
                .weight(BigDecimal.valueOf(1.5))
                .length(BigDecimal.valueOf(38.0))
                .caughtAt(caughtAt)
                .notes("Pegou na meia-água")
                .fishSpecies(species)
                .build();

        FishingTrip fishingTrip = FishingTrip.builder()
                .id(fishingTripId)
                .user(user)
                .startDateTime(startDateTime)
                .endDateTime(endDateTime)
                .location("Lago Paranoá")
                .notes("Manhã produtiva")
                .catches(List.of(catchItem))
                .build();

        when(fishingTripRepository.findByIdWithCatches(fishingTripId))
                .thenReturn(Optional.of(fishingTrip));

        FishingTripResponseDTO response = findFishingTripByIdUseCase.execute(userId, fishingTripId);

        assertNotNull(response);
        assertEquals(fishingTrip.getId(), response.id());
        assertEquals(fishingTrip.getStartDateTime(), response.startDateTime());
        assertEquals(fishingTrip.getEndDateTime(), response.endDateTime());
        assertEquals(fishingTrip.getLocation(), response.location());
        assertEquals(fishingTrip.getNotes(), response.notes());
        assertEquals(1, response.catches().size());

        CatchResponseDTO catchResponse = response.catches().getFirst();
        assertEquals(catchItem.getId(), catchResponse.id());
        assertEquals(catchItem.getWeight(), catchResponse.weight());
        assertEquals(catchItem.getLength(), catchResponse.length());
        assertEquals(catchItem.getCaughtAt(), catchResponse.caughtAt());
        assertEquals(catchItem.getNotes(), catchResponse.notes());
        assertEquals(species.getId(), catchResponse.fishSpecie().id());
        assertEquals(species.getCommonName(), catchResponse.fishSpecie().commonName());
        assertEquals(species.getScientificName(), catchResponse.fishSpecie().scientificName());
        assertEquals(species.getDescription(), catchResponse.fishSpecie().description());

        verify(fishingTripRepository).findByIdWithCatches(fishingTripId);
    }

    @Test
    @DisplayName("Should throw NotFoundException when the fishing trip does not exist")
    void shouldThrowNotFoundExceptionWhenFishingTripDoesNotExist() {
        Long userId = 1L;
        Long fishingTripId = 99L;

        when(fishingTripRepository.findByIdWithCatches(fishingTripId))
                .thenReturn(Optional.empty());

        NotFoundException exception = assertThrows(
                NotFoundException.class,
                () -> findFishingTripByIdUseCase.execute(userId, fishingTripId)
        );

        assertEquals("Fishing Trip Not Found", exception.getMessage());
        verify(fishingTripRepository).findByIdWithCatches(fishingTripId);
    }

    @Test
    @DisplayName("Should throw ForbiddenException when the user is not the owner of the fishing trip")
    void shouldThrowForbiddenExceptionWhenUserIsNotTheOwner() {
        Long requesterUserId = 1L;
        Long ownerUserId = 2L;
        Long fishingTripId = 10L;

        User owner = User.builder()
                .id(ownerUserId)
                .build();

        FishingTrip fishingTrip = FishingTrip.builder()
                .id(fishingTripId)
                .user(owner)
                .build();

        when(fishingTripRepository.findByIdWithCatches(fishingTripId))
                .thenReturn(Optional.of(fishingTrip));

        ForbiddenException exception = assertThrows(
                ForbiddenException.class,
                () -> findFishingTripByIdUseCase.execute(requesterUserId, fishingTripId)
        );

        assertEquals("You do not have permission to access this fishing trip", exception.getMessage());
        verify(fishingTripRepository).findByIdWithCatches(fishingTripId);
    }

}