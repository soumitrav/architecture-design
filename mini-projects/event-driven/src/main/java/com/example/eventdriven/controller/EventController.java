package com.example.eventdriven.controller;

import com.example.eventdriven.event.SimpleEvent;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * REST Controller for managing event-driven operations
 */
@Slf4j
@RestController
@RequestMapping("/api/events")
public class EventController {

    @Autowired
    private ApplicationEventPublisher eventPublisher;

    /**
     * Health check endpoint
     */
    @GetMapping("/health")
    public ResponseEntity<String> health() {
        return ResponseEntity.ok("Event-Driven Application is running!");
    }

    /**
     * Endpoint to publish a simple event
     *
     * @param message The message for the event
     * @return Response with status
     */
    @PostMapping("/publish")
    public ResponseEntity<String> publishEvent(@RequestParam(value = "message", defaultValue = "Hello Event") String message) {
        log.info("Publishing event with message: {}", message);
        SimpleEvent event = new SimpleEvent(this, message);
        eventPublisher.publishEvent(event);
        return ResponseEntity.ok("Event published successfully: " + message);
    }

    /**
     * Endpoint to publish multiple events
     *
     * @param count Number of events to publish
     * @return Response with status
     */
    @PostMapping("/publish-multiple")
    public ResponseEntity<String> publishMultipleEvents(@RequestParam(value = "count", defaultValue = "3") int count) {
        log.info("Publishing {} events", count);
        for (int i = 0; i < count; i++) {
            String message = "Event #" + (i + 1);
            SimpleEvent event = new SimpleEvent(this, message);
            eventPublisher.publishEvent(event);
        }
        return ResponseEntity.ok("Published " + count + " events successfully");
    }
}

