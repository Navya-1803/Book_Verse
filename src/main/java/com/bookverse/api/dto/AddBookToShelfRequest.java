package com.bookverse.api.dto;

public class AddBookToShelfRequest {
    private Long bookId;
    private Long shelfId;

    public Long getBookId() { return bookId; }
    public void setBookId(Long bookId) { this.bookId = bookId; }

    public Long getShelfId() { return shelfId; }
    public void setShelfId(Long shelfId) { this.shelfId = shelfId; }
}