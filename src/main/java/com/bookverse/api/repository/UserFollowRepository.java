package com.bookverse.api.repository;

import com.bookverse.api.model.UserFollow;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface UserFollowRepository extends JpaRepository<UserFollow, Long> {

    // Get all users that a specific person is following
    List<UserFollow> findByFollowerId(Long followerId);

    // Get all followers of a specific person
    List<UserFollow> findByFollowingId(Long followingId);

    // Check if a specific follow relationship already exists
    Optional<UserFollow> findByFollowerIdAndFollowingId(Long followerId, Long followingId);
}