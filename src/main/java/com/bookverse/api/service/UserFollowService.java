package com.bookverse.api.service;

import com.bookverse.api.model.User;
import com.bookverse.api.model.UserFollow;
import com.bookverse.api.repository.UserFollowRepository;
import com.bookverse.api.repository.UserRepository;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class UserFollowService {

    private final UserFollowRepository followRepository;
    private final UserRepository userRepository;

    public UserFollowService(UserFollowRepository followRepository, UserRepository userRepository) {
        this.followRepository = followRepository;
        this.userRepository = userRepository;
    }

    private User getCurrentUser() {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        return userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("Authenticated user not found"));
    }

    public String followUser(String targetUsername) {
        User currentUser = getCurrentUser();

        // 1. Check if user is trying to follow themselves
        if (currentUser.getUsername().equalsIgnoreCase(targetUsername)) {
            throw new RuntimeException("You cannot follow yourself.");
        }

        // 2. Find the target user
        User targetUser = userRepository.findByUsername(targetUsername)
                .orElseThrow(() -> new RuntimeException("User '" + targetUsername + "' not found."));

        // 3. Check if already following
        if (followRepository.findByFollowerIdAndFollowingId(currentUser.getId(), targetUser.getId()).isPresent()) {
            throw new RuntimeException("You are already following " + targetUsername);
        }

        // 4. Create the follow relationship
        UserFollow follow = new UserFollow();
        follow.setFollower(currentUser);
        follow.setFollowing(targetUser);
        followRepository.save(follow);

        return "You are now following " + targetUsername;
    }

    // Helper methods to return just the usernames of followers/following
    public List<String> getMyFollowers() {
        User currentUser = getCurrentUser();
        return followRepository.findByFollowingId(currentUser.getId())
                .stream()
                .map(follow -> follow.getFollower().getUsername())
                .collect(Collectors.toList());
    }

    public List<String> getWhoIAmFollowing() {
        User currentUser = getCurrentUser();
        return followRepository.findByFollowerId(currentUser.getId())
                .stream()
                .map(follow -> follow.getFollowing().getUsername())
                .collect(Collectors.toList());
    }
}