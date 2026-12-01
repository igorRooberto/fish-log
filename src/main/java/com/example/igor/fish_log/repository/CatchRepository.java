package com.example.igor.fish_log.repository;

import org.springframework.stereotype.Repository;

@Repository
public interface CatchRepository {

    boolean existsByFishSpeciesId(Long fishSpecieId);
}
