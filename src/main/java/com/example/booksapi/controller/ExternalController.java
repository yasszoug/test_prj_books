package com.example.booksapi.controller;

import com.example.booksapi.service.ExternalBookService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/external")
public class ExternalController {
    private final ExternalBookService external;

    public ExternalController(ExternalBookService external) { this.external = external; }

    @GetMapping("/isbn")
    public ResponseEntity<Object> byIsbn(@RequestParam String isbn) {
        try {
            Object data = external.fetchByIsbn(isbn);
            return ResponseEntity.ok(data);
        } catch (Exception e) {
            return ResponseEntity.status(502).body(Map.of("error", "External request failed", "details", e.getMessage()));
        }
    }
}
