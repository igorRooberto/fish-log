package com.example.igor.fish_log.application.repository;

import com.example.igor.fish_log.application.domain.entities.Bait;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BaitRepository extends JpaRepository<Bait, Long> {

    boolean existsByName(String name);

    boolean existsByNameAndIdNot(String name, Long id);
}
