package com.bookverse.api.dto;

import java.time.LocalDate;

public class BookDto {
    private String isbn;
    private String title;
    private String author;
    private String description;
    private Integer pageCount;
    private String genre;
    private LocalDate publishedDate;

    // --- Getters and Setters ---

    public String getIsbn() { return isbn; }
    public void setIsbn(String isbn) { this.isbn = isbn; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getAuthor() { return author; }
    public void setAuthor(String author) { this.author = author; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public Integer getPageCount() { return pageCount; }
    public void setPageCount(Integer pageCount) { this.pageCount = pageCount; }

    public String getGenre() { return genre; }
    public void setGenre(String genre) { this.genre = genre; }

    public java.time.LocalDate getPublishedDate() { return publishedDate; }
    public void setPublishedDate(java.time.LocalDate publishedDate) { this.publishedDate = publishedDate; }

}