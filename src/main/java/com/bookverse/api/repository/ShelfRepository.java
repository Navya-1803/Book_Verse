package com.bookverse.api.repository;

import com.bookverse.api.model.Shelf;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface ShelfRepository extends JpaRepository<Shelf, Long> {
    // Finds all shelves belonging to a specific user ID
    List<Shelf> findByUserId(Long userId);

    // Checks if a user already has a shelf with a specific name
    Optional<Shelf> findByUserIdAndName(Long userId, String name);
}