package com.bookverse.api.repository;

import com.bookverse.api.model.ReadingGoal;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface ReadingGoalRepository extends JpaRepository<ReadingGoal, Long> {
    // Find a user's goal for a specific year
    Optional<ReadingGoal> findByUserIdAndYear(Long userId, Integer year);
}