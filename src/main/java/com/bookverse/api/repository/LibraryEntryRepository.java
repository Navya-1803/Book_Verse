package com.bookverse.api.repository;

import com.bookverse.api.model.LibraryEntry;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface LibraryEntryRepository extends JpaRepository<LibraryEntry, Long> {
    // Get all books on a specific shelf
    List<LibraryEntry> findByShelfId(Long shelfId);

    // Check if a user already added this book to this specific shelf
    Optional<LibraryEntry> findByUserIdAndBookIdAndShelfId(Long userId, Long bookId, Long shelfId);
}