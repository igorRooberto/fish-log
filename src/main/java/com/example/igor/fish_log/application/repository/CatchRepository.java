package com.example.igor.fish_log.application.repository;

import com.example.igor.fish_log.application.domain.entities.Catch;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CatchRepository extends JpaRepository<Catch, Long> {

    boolean existsByIdAndFishingTripUserId(Long catchId, Long userId);
}
