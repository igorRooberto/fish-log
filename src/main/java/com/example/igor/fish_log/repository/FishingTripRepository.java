package com.example.igor.fish_log.repository;

import com.example.igor.fish_log.domain.entities.FishingTrip;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface FishingTripRepository extends JpaRepository<FishingTrip, Long> {
}
