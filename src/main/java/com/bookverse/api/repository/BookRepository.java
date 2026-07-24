package com.bookverse.api.repository;

import com.bookverse.api.model.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface BookRepository extends JpaRepository<Book, Long> {
    // Spring Data JPA magic: automatically creates a query to search by ISBN
    Optional<Book> findByIsbn(String isbn);

    // Automatically creates a query to find all books by a specific genre
    List<Book> findByGenre(String genre);

    @Override
    List<Book> findAll();
}