package com.example.igor.fish_log.application.repository;

import com.example.igor.fish_log.application.domain.entities.Catch;
import com.example.igor.fish_log.application.domain.entities.FishSpecies;
import com.example.igor.fish_log.application.domain.entities.FishingTrip;
import com.example.igor.fish_log.authorization.domain.entities.User;
import com.example.igor.fish_log.authorization.domain.enums.UserRole;
import jakarta.persistence.EntityManager;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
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
class CatchRepositoryTest {

    @Autowired
    private CatchRepository catchRepository;

    @Autowired
    private EntityManager entityManager;

    private User user;
    private FishingTrip trip;
    private FishSpecies fishSpecie;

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

        trip = FishingTrip.builder()
                .tripDate(LocalDate.now())
                .location("Lago Paranoá")
                .user(user)
                .build();
        entityManager.persist(trip);

        fishSpecie = FishSpecies.builder()
                .commonName("Tucunaré")
                .scientificName("Cichla ocellaris")
                .description("Peixe predador de água doce muito comum na pesca esportiva.")
                .build();
        entityManager.persist(fishSpecie);

        entityManager.flush();
    }


    @Nested
    @DisplayName("findByIdAndFishingTripIdWithDetails")
    class FindByIdAndFishingTripIdWithDetailsTests {

        @Test
        @DisplayName("should return catch with details when catch exists in trip")
        void shouldReturnCatchWithDetailsWhenCatchExistsInTrip() {
            // Arrange
            Catch fishCatch = Catch.builder()
                    .weight(new BigDecimal("2.50"))
                    .length(new BigDecimal("45.00"))
                    .caughtAt(LocalDateTime.now())
                    .fishingTrip(trip)
                    .fishSpecies(fishSpecie)
                    .build();
            entityManager.persist(fishCatch);

            entityManager.flush();
            entityManager.clear();

            //act
            Optional<Catch> result = catchRepository.findByIdAndFishingTripIdWithDetails(fishCatch.getId(), trip.getId());

            //assert
            assertTrue(result.isPresent());
            Catch found = result.get();

            assertEquals(fishCatch.getId(), found.getId());
            assertEquals(new BigDecimal("2.50"), found.getWeight());
            assertEquals(new BigDecimal("45.00"), found.getLength());

            assertNotNull(found.getFishSpecies());
            assertEquals("Tucunaré", found.getFishSpecies().getCommonName());

            assertNotNull(found.getFishingTrip());
            assertEquals(trip.getId(), found.getFishingTrip().getId());
            assertEquals("Lago Paranoá", found.getFishingTrip().getLocation());
        }

        @Test
        @DisplayName("should return empty when catch belongs to another trip")
        void shouldReturnEmptyWhenCatchBelongsToAnotherTrip() {
            //arrange
            FishingTrip anotherFishingTrip = FishingTrip.builder()
                    .tripDate(LocalDate.now())
                    .location("Lago Paranoá")
                    .user(user)
                    .build();
            entityManager.persist(anotherFishingTrip);

            Catch fishCatch = Catch.builder()
                    .weight(new BigDecimal("2.50"))
                    .length(new BigDecimal("45.00"))
                    .caughtAt(LocalDateTime.now())
                    .fishingTrip(trip)
                    .fishSpecies(fishSpecie)
                    .build();
            entityManager.persist(fishCatch);

            entityManager.flush();
            entityManager.clear();

            //act
            Optional<Catch> result = catchRepository.findByIdAndFishingTripIdWithDetails(fishCatch.getId(), anotherFishingTrip.getId());

            //assert
            assertThat(result.isEmpty());
        }

    }

    @Nested
    @DisplayName("findByIdAndFishingTripId")
    class FindByIdAndFishingTripIdTests {

        @Test
        @DisplayName("should return catch when catch exists in trip")
        void shouldReturnCatchWhenCatchExistsInTrip() {
            //arrange
            Catch fishCatch = Catch.builder()
                    .weight(new BigDecimal("2.50"))
                    .length(new BigDecimal("45.00"))
                    .caughtAt(LocalDateTime.now())
                    .fishingTrip(trip)
                    .fishSpecies(fishSpecie)
                    .build();
            entityManager.persist(fishCatch);

            entityManager.flush();
            entityManager.clear();

            //act
            Optional<Catch> result = catchRepository.findByIdAndFishingTripId(fishCatch.getId(), trip.getId());

            //assert
            assertTrue(result.isPresent());
            Catch found = result.get();

            assertEquals(fishCatch.getId(), found.getId());
            assertEquals(new BigDecimal("2.50"), found.getWeight());
            assertEquals(new BigDecimal("45.00"), found.getLength());

            assertNotNull(found.getFishingTrip());
            assertEquals(trip.getId(), found.getFishingTrip().getId());
            assertEquals("Lago Paranoá", found.getFishingTrip().getLocation());
        }

        @Test
        @DisplayName("should return empty when catch belongs to another trip")
        void shouldReturnEmptyWhenCatchBelongsToAnotherTrip() {
            //arrange
            FishingTrip anotherFishingTrip = FishingTrip.builder()
                    .tripDate(LocalDate.now())
                    .location("Lago Paranoá")
                    .user(user)
                    .build();
            entityManager.persist(anotherFishingTrip);

            Catch fishCatch = Catch.builder()
                    .weight(new BigDecimal("2.50"))
                    .length(new BigDecimal("45.00"))
                    .caughtAt(LocalDateTime.now())
                    .fishingTrip(trip)
                    .fishSpecies(fishSpecie)
                    .build();
            entityManager.persist(fishCatch);

            entityManager.flush();
            entityManager.clear();

            //act
            Optional<Catch> result = catchRepository.findByIdAndFishingTripId(fishCatch.getId(), anotherFishingTrip.getId());

            //assert
            assertThat(result.isEmpty());
        }
    }
}