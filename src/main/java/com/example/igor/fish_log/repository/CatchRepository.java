package com.example.igor.fish_log.repository;

import com.example.igor.fish_log.domain.entities.Catch;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CatchRepository extends JpaRepository<Catch, Long> {

    boolean existsByFishSpeciesId(Long fishSpecieId);
}
