package com.bookverse.api.service;

import com.bookverse.api.dto.ReadingGoalDto;
import com.bookverse.api.model.ReadingGoal;
import com.bookverse.api.model.User;
import com.bookverse.api.repository.ReadingGoalRepository;
import com.bookverse.api.repository.UserRepository;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class ReadingGoalService {

    private final ReadingGoalRepository goalRepository;
    private final UserRepository userRepository;

    public ReadingGoalService(ReadingGoalRepository goalRepository, UserRepository userRepository) {
        this.goalRepository = goalRepository;
        this.userRepository = userRepository;
    }

    private User getCurrentUser() {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        return userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("Authenticated user not found"));
    }

    public ReadingGoal setOrUpdateGoal(ReadingGoalDto request) {
        User user = getCurrentUser();

        // Check if a goal for this year already exists
        Optional<ReadingGoal> existingGoal = goalRepository.findByUserIdAndYear(user.getId(), request.getYear());

        ReadingGoal goal;
        if (existingGoal.isPresent()) {
            // Update existing
            goal = existingGoal.get();
        } else {
            // Create new
            goal = new ReadingGoal();
            goal.setUser(user);
            goal.setYear(request.getYear());
        }

        // Apply targets (allowing users to update them)
        goal.setTargetBooks(request.getTargetBooks());
        goal.setTargetPages(request.getTargetPages());

        return goalRepository.save(goal);
    }

    public ReadingGoal getGoalForYear(Integer year) {
        User user = getCurrentUser();
        return goalRepository.findByUserIdAndYear(user.getId(), year)
                .orElseThrow(() -> new RuntimeException("No reading goal found for year " + year));
    }
}