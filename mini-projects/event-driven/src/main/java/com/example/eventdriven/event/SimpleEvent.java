package com.example.eventdriven.event;

import lombok.Getter;
import lombok.Setter;
import org.springframework.context.ApplicationEvent;

/**
 * Simple event class extending ApplicationEvent for Spring event mechanism
 */
@Getter
@Setter
public class SimpleEvent extends ApplicationEvent {

    private String message;
    private long timeStamp;

    public SimpleEvent(Object source, String message) {
        super(source);
        this.message = message;
        this.timeStamp = System.currentTimeMillis();
    }

    @Override
    public String toString() {
        return "SimpleEvent{" +
                "message='" + message + '\'' +
                ", timestamp=" + timeStamp +
                '}';
    }
}

