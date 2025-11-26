package com.example.booksapi.controller;

import com.example.booksapi.events.EventPublisherService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/events")
public class EventController {
    private final EventPublisherService publisher;

    public EventController(EventPublisherService publisher) { this.publisher = publisher; }

    @PostMapping("/publish")
    public ResponseEntity<Object> publish(@RequestParam String file, @RequestParam String topic) {
        try {
            publisher.publishFromFile(file, topic);
            return ResponseEntity.ok("Published to topic " + topic);
        } catch (Exception e) {
            return ResponseEntity.status(500).body(Map.of("error", e.getMessage()));
        }
    }
}
