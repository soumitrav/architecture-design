package com.example.eventdriven.listener;

import com.example.eventdriven.event.SimpleEvent;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

/**
 * Event listener component that listens to SimpleEvent events
 */
@Slf4j
@Component
public class EventListenerBean {

    /**
     * Handles SimpleEvent triggered by event publisher
     *
     * @param event The SimpleEvent to be processed
     */
    @EventListener
    public void onSimpleEvent(SimpleEvent event) {
        log.info("Event received: {}", event.getMessage());
        log.info("Event timestamp: {}", event.getTimeStamp());
        log.info("Processing event: {}", event);
    }
}

