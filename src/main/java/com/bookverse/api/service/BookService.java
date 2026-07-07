package com.bookverse.api.service;

import com.bookverse.api.dto.BookDto;
import com.bookverse.api.model.Book;
import com.bookverse.api.repository.BookRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookService {

    private final BookRepository bookRepository;

    public BookService(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    public Book addBook(BookDto request) {
        // Prevent duplicate books by ISBN
        if (request.getIsbn() != null && bookRepository.findByIsbn(request.getIsbn()).isPresent()) {
            throw new RuntimeException("A book with this ISBN already exists in the catalog");
        }

        Book book = new Book();
        book.setIsbn(request.getIsbn());
        book.setTitle(request.getTitle());
        book.setAuthor(request.getAuthor());
        book.setDescription(request.getDescription());
        book.setPageCount(request.getPageCount());
        book.setGenre(request.getGenre());
        book.setPublishedDate(request.getPublishedDate());

        return bookRepository.save(book);
    }

    public List<Book> getAllBooks() {
        return bookRepository.findAll();
    }
}