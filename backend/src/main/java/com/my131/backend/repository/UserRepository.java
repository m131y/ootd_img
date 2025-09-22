package com.my131.backend.repository;

import com.my131.backend.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository <User, Long> {
    boolean existsByUsername(String username);
    boolean existByEmail(String email);
}
