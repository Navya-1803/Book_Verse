package com.bookverse.api.controller;

import com.bookverse.api.dto.ReadingSessionDto;
import com.bookverse.api.model.ReadingSession;
import com.bookverse.api.service.ReadingSessionService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/sessions")
public class ReadingSessionController {

    private final ReadingSessionService sessionService;

    public ReadingSessionController(ReadingSessionService sessionService) {
        this.sessionService = sessionService;
    }

    @PostMapping
    public ResponseEntity<?> logSession(@RequestBody ReadingSessionDto request) {
        try {
            ReadingSession savedSession = sessionService.logSession(request);
            return ResponseEntity.ok("Reading session logged successfully! Pages read: " +
                    (savedSession.getEndPage() - savedSession.getStartPage()));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @GetMapping
    public ResponseEntity<?> getMySessions() {
        try {
            return ResponseEntity.ok(sessionService.getMySessions());
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}