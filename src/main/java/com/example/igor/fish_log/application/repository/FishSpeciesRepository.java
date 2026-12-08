package com.example.igor.fish_log.application.repository;

import com.example.igor.fish_log.application.domain.entities.FishSpecies;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface FishSpeciesRepository extends JpaRepository<FishSpecies, Long> {

    boolean existsByCommonName(String commonName);

    boolean existsByScientificName(String scientificName);
}
