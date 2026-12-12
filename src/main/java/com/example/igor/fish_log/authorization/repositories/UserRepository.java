package com.example.igor.fish_log.authorization.repositories;

import com.example.igor.fish_log.authorization.domain.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {


    boolean existsByEmail(String email);
}
