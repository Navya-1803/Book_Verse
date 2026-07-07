package com.bookverse.api.controller;

import com.bookverse.api.dto.ReadingGoalDto;
import com.bookverse.api.model.ReadingGoal;
import com.bookverse.api.service.ReadingGoalService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/goals")
public class ReadingGoalController {

    private final ReadingGoalService goalService;

    public ReadingGoalController(ReadingGoalService goalService) {
        this.goalService = goalService;
    }

    @PostMapping
    public ResponseEntity<?> setGoal(@RequestBody ReadingGoalDto request) {
        try {
            ReadingGoal savedGoal = goalService.setOrUpdateGoal(request);
            return ResponseEntity.ok(savedGoal);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    // Example URL: GET /api/goals/2026
    @GetMapping("/{year}")
    public ResponseEntity<?> getGoal(@PathVariable Integer year) {
        try {
            return ResponseEntity.ok(goalService.getGoalForYear(year));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}