package com.bookverse.api.controller;

import com.bookverse.api.dto.ShelfDto;
import com.bookverse.api.model.Shelf;
import com.bookverse.api.service.ShelfService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/shelves")
public class ShelfController {

    private final ShelfService shelfService;

    public ShelfController(ShelfService shelfService) {
        this.shelfService = shelfService;
    }

    @PostMapping
    public ResponseEntity<?> createShelf(@RequestBody ShelfDto request) {
        try {
            Shelf savedShelf = shelfService.createShelf(request);
            // We just return a success message for now, avoiding circular JSON references
            return ResponseEntity.ok("Shelf '" + savedShelf.getName() + "' created successfully!");
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @GetMapping
    public ResponseEntity<?> getMyShelves() {
        try {
            List<Shelf> shelves = shelfService.getUserShelves();
            // Map the Shelf objects to just their names/IDs to keep the JSON clean
            var response = shelves.stream().map(shelf ->
                    new Object() {
                        public final Long id = shelf.getId();
                        public final String name = shelf.getName();
                    }
            ).toList();
            return ResponseEntity.ok(response);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}