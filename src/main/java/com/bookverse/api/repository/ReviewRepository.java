package com.bookverse.api.repository;

import com.bookverse.api.model.Review;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface ReviewRepository extends JpaRepository<Review, Long> {

    // Fetch all reviews for a specific book to display on the book's detail page
    List<Review> findByBookId(Long bookId);

    // Fetch all reviews written by a specific user to display on their profile
    List<Review> findByUserId(Long userId);

    // Check if a user has already reviewed a specific book
    Optional<Review> findByUserIdAndBookId(Long userId, Long bookId);
}