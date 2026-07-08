package com.bookverse.api.service;

import com.bookverse.api.dto.ReviewDto;
import com.bookverse.api.model.Book;
import com.bookverse.api.model.Review;
import com.bookverse.api.model.User;
import com.bookverse.api.repository.BookRepository;
import com.bookverse.api.repository.ReviewRepository;
import com.bookverse.api.repository.UserRepository;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ReviewService {

    private final ReviewRepository reviewRepository;
    private final BookRepository bookRepository;
    private final UserRepository userRepository;

    public ReviewService(ReviewRepository reviewRepository, BookRepository bookRepository, UserRepository userRepository) {
        this.reviewRepository = reviewRepository;
        this.bookRepository = bookRepository;
        this.userRepository = userRepository;
    }

    private User getCurrentUser() {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        return userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("Authenticated user not found"));
    }

    public Review addReview(ReviewDto request) {
        User user = getCurrentUser();

        // 1. Validate Rating
        if (request.getRating() == null || request.getRating() < 1 || request.getRating() > 5) {
            throw new RuntimeException("Rating must be between 1 and 5 stars");
        }

        // 2. Ensure Book Exists
        Book book = bookRepository.findById(request.getBookId())
                .orElseThrow(() -> new RuntimeException("Book not found"));

        // 3. Prevent Duplicate Reviews
        if (reviewRepository.findByUserIdAndBookId(user.getId(), book.getId()).isPresent()) {
            throw new RuntimeException("You have already reviewed this book. Please edit your existing review instead.");
        }

        // 4. Save Review
        Review review = new Review();
        review.setUser(user);
        review.setBook(book);
        review.setRating(request.getRating());
        review.setContent(request.getContent());
        review.setContainsSpoilers(request.getContainsSpoilers() != null ? request.getContainsSpoilers() : false);

        return reviewRepository.save(review);
    }

    public List<Review> getReviewsForBook(Long bookId) {
        // We do not require authentication to read reviews, so anyone can call this!
        return reviewRepository.findByBookId(bookId);
    }
}