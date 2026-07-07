package com.bookverse.api.service;

import com.bookverse.api.dto.ShelfDto;
import com.bookverse.api.model.Shelf;
import com.bookverse.api.model.User;
import com.bookverse.api.repository.ShelfRepository;
import com.bookverse.api.repository.UserRepository;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ShelfService {

    private final ShelfRepository shelfRepository;
    private final UserRepository userRepository;

    public ShelfService(ShelfRepository shelfRepository, UserRepository userRepository) {
        this.shelfRepository = shelfRepository;
        this.userRepository = userRepository;
    }

    // Helper method to get the currently logged-in user
    private User getCurrentUser() {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        return userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("Authenticated user not found in database"));
    }

    public Shelf createShelf(ShelfDto request) {
        User user = getCurrentUser();

        // Prevent duplicate shelf names for the same user
        if (shelfRepository.findByUserIdAndName(user.getId(), request.getName()).isPresent()) {
            throw new RuntimeException("You already have a shelf named '" + request.getName() + "'");
        }

        Shelf newShelf = new Shelf(request.getName(), user);
        return shelfRepository.save(newShelf);
    }

    public List<Shelf> getUserShelves() {
        User user = getCurrentUser();
        return shelfRepository.findByUserId(user.getId());
    }
}