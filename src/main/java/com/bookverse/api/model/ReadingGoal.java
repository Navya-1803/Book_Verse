package com.bookverse.api.model;

import jakarta.persistence.*;

@Entity
@Table(name = "reading_goals")
public class ReadingGoal {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @Column(name = "goal_year", nullable = false)
    private Integer year; // e.g., 2026

    @Column(name = "target_books")
    private Integer targetBooks;

    @Column(name = "target_pages")
    private Integer targetPages;

    public ReadingGoal() {}

    // --- Getters and Setters ---
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }

    public Integer getYear() { return year; }
    public void setYear(Integer year) { this.year = year; }

    public Integer getTargetBooks() { return targetBooks; }
    public void setTargetBooks(Integer targetBooks) { this.targetBooks = targetBooks; }

    public Integer getTargetPages() { return targetPages; }
    public void setTargetPages(Integer targetPages) { this.targetPages = targetPages; }
}