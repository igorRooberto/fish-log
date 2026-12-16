package com.example.igor.fish_log.application.repository;

import com.example.igor.fish_log.application.domain.entities.Catch;
import com.example.igor.fish_log.application.domain.entities.FishSpecies;
import com.example.igor.fish_log.application.domain.entities.FishingTrip;
import com.example.igor.fish_log.authorization.domain.entities.User;
import com.example.igor.fish_log.authorization.domain.enums.UserRole;
import jakarta.persistence.EntityManager;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.test.context.ActiveProfiles;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Optional;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
@ActiveProfiles("test")
class FishingTripRepositoryTest {

    @Autowired
    private FishingTripRepository fishingTripRepository;

    @Autowired
    private EntityManager entityManager;

    private User user;

    @BeforeEach
    void setUp() {
        user = User.builder()
                .email("igor@email.com")
                .passwordHash("ENCRYPTED-PASSWORD")
                .active(true)
                .emailVerified(false)
                .role(UserRole.USER)
                .build();

        entityManager.persist(user);
    }

    @Test
    @DisplayName("Should Find By Id With Catches Successfully")
    void shouldFindByIdWithCatchesSuccessfully() {
        // Arrange
        FishingTrip trip = FishingTrip.builder()
                .tripDate(LocalDate.now())
                .location("Lago Paranoá")
                .user(user)
                .build();
        entityManager.persist(trip);

        FishSpecies fishSpecies = FishSpecies.builder()
                .commonName("Tucunaré")
                .scientificName("Cichla ocellaris")
                .description("Peixe predador de água doce muito comum na pesca esportiva.")
                .build();
        entityManager.persist(fishSpecies);

        Catch fishCatch = Catch.builder()
                .weight(new BigDecimal("2.50"))
                .length(new BigDecimal("45.00"))
                .caughtAt(LocalDateTime.now())
                .fishingTrip(trip)
                .fishSpecies(fishSpecies)
                .build();
        entityManager.persist(fishCatch);

        entityManager.flush();
        entityManager.clear();

        //act
        Optional<FishingTrip> fishingTrip = fishingTripRepository.findByIdWithCatches(trip.getId());

        //assert
        assertTrue(fishingTrip.isPresent());
        assertEquals(1, fishingTrip.get().getCatches().size());
        assertEquals("Tucunaré", fishingTrip.get().getCatches().getFirst().getFishSpecies().getCommonName());
    }

    @Test
    @DisplayName("Should Return Optional Empty When FishingTrip Is Not Found")
    void shouldReturnOptionalEmptyWhenFishingTripWithCatchesIsNotFound(){
        //arrange
        Long fishingTripId = 12L;

        //act
        Optional<FishingTrip> fishingTrip = fishingTripRepository.findByIdWithCatches(fishingTripId);

        //assert
        assertThat(fishingTrip.isEmpty());
    }
}