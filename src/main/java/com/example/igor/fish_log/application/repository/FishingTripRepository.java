package com.example.igor.fish_log.application.repository;

import com.example.igor.fish_log.application.domain.entities.FishingTrip;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface FishingTripRepository extends JpaRepository<FishingTrip, Long> {

    Page<FishingTrip> findByUser_Id(Long userId, Pageable pageable);

    @Query("""
        SELECT ft FROM FishingTrip ft
        LEFT JOIN FETCH ft.catches c
        LEFT JOIN FETCH c.fishSpecies
        WHERE ft.id = :fishingTripId
        """)
    Optional<FishingTrip> findByIdWithCatches(@Param("fishingTripId") Long fishingTripId);


}
