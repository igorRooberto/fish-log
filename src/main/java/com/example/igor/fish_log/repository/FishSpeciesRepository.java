package com.example.igor.fish_log.repository;

import com.example.igor.fish_log.domain.entities.FishSpecies;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface FishSpeciesRepository extends JpaRepository<FishSpecies, Long> {

    boolean existsByCommonNameOrScientificName(
            String commonName,
            String scientificName
    );
}
