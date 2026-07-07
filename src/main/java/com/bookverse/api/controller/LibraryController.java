package com.bookverse.api.controller;

import com.bookverse.api.dto.AddBookToShelfRequest;
import com.bookverse.api.model.LibraryEntry;
import com.bookverse.api.service.LibraryService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/library")
public class LibraryController {

    private final LibraryService libraryService;

    public LibraryController(LibraryService libraryService) {
        this.libraryService = libraryService;
    }

    @PostMapping("/add")
    public ResponseEntity<?> addBookToShelf(@RequestBody AddBookToShelfRequest request) {
        try {
            LibraryEntry savedEntry = libraryService.addBookToShelf(request);
            return ResponseEntity.ok("Book successfully added to shelf!");
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}