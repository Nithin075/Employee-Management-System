package com.example.repository; // Fix: Remove '.demo'

import com.example.model.User; // Fix: Remove '.demo'
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByUsername(String username);
}