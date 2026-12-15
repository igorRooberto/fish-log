package com.example.igor.fish_log.application.repository;

import com.example.igor.fish_log.application.domain.entities.Catch;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface CatchRepository extends JpaRepository<Catch, Long> {

    @Query("""
    SELECT c FROM Catch c
    JOIN FETCH c.fishSpecies
    JOIN FETCH c.fishingTrip ft
    WHERE c.id = :catchId AND ft.id = :tripId
""")
    Optional<Catch> findByIdAndFishingTripIdWithDetails(
            @Param("catchId") Long catchId,
            @Param("tripId") Long tripId
    );

    @Query("""
    SELECT c FROM Catch c
    JOIN FETCH c.fishingTrip ft
    WHERE c.id = :catchId AND ft.id = :tripId
""")
    Optional<Catch> findByIdAndFishingTripId(
            @Param("catchId") Long catchId,
            @Param("tripId") Long tripId
    );


}
