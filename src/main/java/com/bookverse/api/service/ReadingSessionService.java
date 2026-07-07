package com.bookverse.api.service;

import com.bookverse.api.dto.ReadingSessionDto;
import com.bookverse.api.model.Book;
import com.bookverse.api.model.ReadingSession;
import com.bookverse.api.model.User;
import com.bookverse.api.repository.BookRepository;
import com.bookverse.api.repository.ReadingSessionRepository;
import com.bookverse.api.repository.UserRepository;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ReadingSessionService {

    private final ReadingSessionRepository sessionRepository;
    private final BookRepository bookRepository;
    private final UserRepository userRepository;

    public ReadingSessionService(ReadingSessionRepository sessionRepository,
                                 BookRepository bookRepository,
                                 UserRepository userRepository) {
        this.sessionRepository = sessionRepository;
        this.bookRepository = bookRepository;
        this.userRepository = userRepository;
    }

    private User getCurrentUser() {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        return userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("Authenticated user not found"));
    }

    public ReadingSession logSession(ReadingSessionDto request) {
        User user = getCurrentUser();

        Book book = bookRepository.findById(request.getBookId())
                .orElseThrow(() -> new RuntimeException("Book not found"));

        if (request.getEndPage() < request.getStartPage()) {
            throw new RuntimeException("End page cannot be less than start page");
        }

        ReadingSession session = new ReadingSession();
        session.setUser(user);
        session.setBook(book);
        session.setStartPage(request.getStartPage());
        session.setEndPage(request.getEndPage());
        session.setDurationMinutes(request.getDurationMinutes());
        session.setSessionDate(request.getSessionDate());
        session.setNotes(request.getNotes());

        return sessionRepository.save(session);
    }

    public List<ReadingSession> getMySessions() {
        User user = getCurrentUser();
        return sessionRepository.findByUserId(user.getId());
    }
}