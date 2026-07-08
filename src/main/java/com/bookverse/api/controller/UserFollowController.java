package com.bookverse.api.controller;

import com.bookverse.api.service.UserFollowService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/social")
public class UserFollowController {

    private final UserFollowService followService;

    public UserFollowController(UserFollowService followService) {
        this.followService = followService;
    }

    @PostMapping("/follow/{targetUsername}")
    public ResponseEntity<?> followUser(@PathVariable String targetUsername) {
        try {
            String message = followService.followUser(targetUsername);
            return ResponseEntity.ok(message);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @GetMapping("/followers")
    public ResponseEntity<?> getFollowers() {
        return ResponseEntity.ok(followService.getMyFollowers());
    }

    @GetMapping("/following")
    public ResponseEntity<?> getFollowing() {
        return ResponseEntity.ok(followService.getWhoIAmFollowing());
    }
}