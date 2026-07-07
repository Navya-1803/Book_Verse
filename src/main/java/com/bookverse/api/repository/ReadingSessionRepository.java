package com.bookverse.api.repository;

import com.bookverse.api.model.ReadingSession;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ReadingSessionRepository extends JpaRepository<ReadingSession, Long> {
    // Get all reading sessions for a specific user, useful for their main dashboard
    List<ReadingSession> findByUserId(Long userId);

    // Get all reading sessions for a specific book by a specific user
    List<ReadingSession> findByUserIdAndBookId(Long userId, Long bookId);
}