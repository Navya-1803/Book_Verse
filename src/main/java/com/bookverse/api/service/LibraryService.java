package com.bookverse.api.service;

import com.bookverse.api.dto.AddBookToShelfRequest;
import com.bookverse.api.model.Book;
import com.bookverse.api.model.LibraryEntry;
import com.bookverse.api.model.Shelf;
import com.bookverse.api.model.User;
import com.bookverse.api.repository.BookRepository;
import com.bookverse.api.repository.LibraryEntryRepository;
import com.bookverse.api.repository.ShelfRepository;
import com.bookverse.api.repository.UserRepository;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LibraryService {

    private final LibraryEntryRepository libraryEntryRepository;
    private final BookRepository bookRepository;
    private final ShelfRepository shelfRepository;
    private final UserRepository userRepository;

    public LibraryService(LibraryEntryRepository libraryEntryRepository,
                          BookRepository bookRepository,
                          ShelfRepository shelfRepository,
                          UserRepository userRepository) {
        this.libraryEntryRepository = libraryEntryRepository;
        this.bookRepository = bookRepository;
        this.shelfRepository = shelfRepository;
        this.userRepository = userRepository;
    }

    private User getCurrentUser() {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        return userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("Authenticated user not found"));
    }

    public LibraryEntry addBookToShelf(AddBookToShelfRequest request) {
        User user = getCurrentUser();

        // 1. Find the Book
        Book book = bookRepository.findById(request.getBookId())
                .orElseThrow(() -> new RuntimeException("Book not found in catalog"));

        // 2. Find the Shelf
        Shelf shelf = shelfRepository.findById(request.getShelfId())
                .orElseThrow(() -> new RuntimeException("Shelf not found"));

        // 3. Security Check: Does this shelf belong to the currently logged-in user?
        if (!shelf.getUser().getId().equals(user.getId())) {
            throw new RuntimeException("Access denied: You do not own this shelf");
        }

        // 4. Duplicate Check: Is the book already on this exact shelf?
        if (libraryEntryRepository.findByUserIdAndBookIdAndShelfId(user.getId(), book.getId(), shelf.getId()).isPresent()) {
            throw new RuntimeException("This book is already on the '" + shelf.getName() + "' shelf");
        }

        // 5. Create the link
        LibraryEntry entry = new LibraryEntry();
        entry.setUser(user);
        entry.setBook(book);
        entry.setShelf(shelf);

        return libraryEntryRepository.save(entry);
    }
}