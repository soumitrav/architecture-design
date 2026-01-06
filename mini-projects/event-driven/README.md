# Event-Driven Application

A Spring Boot application demonstrating event-driven architecture using Spring's ApplicationEvent framework.

## Project Overview

This application showcases how to implement event-driven patterns in Spring Boot with:
- Custom event classes
- Event publishers (controllers)
- Event listeners (components)
- REST API endpoints for event management

## Project Structure

```
event-driven/
├── pom.xml                                    # Maven configuration with Spring Boot dependencies
├── README.md                                  # This file
├── ARCHITECTURE.md                            # Architecture documentation
└── src/
    └── main/
        ├── java/com/example/eventdriven/
        │   ├── EventDrivenApplication.java    # Spring Boot main class
        │   ├── controller/
        │   │   └── EventController.java       # REST endpoints for event publishing
        │   ├── event/
        │   │   └── SimpleEvent.java           # Custom event class
        │   └── listener/
        │       └── EventListenerBean.java     # Event listener component
        └── resources/
            └── application.yml                # Application configuration
```

## Key Components

### 1. EventDrivenApplication (Main Class)
- Spring Boot entry point
- Starts the application context
- Enables component scanning and auto-configuration

### 2. SimpleEvent (Custom Event)
- Extends `ApplicationEvent`
- Contains event message and timestamp
- Used for event communication

### 3. EventController (REST Endpoints)
- **GET `/api/events/health`** - Health check endpoint
- **POST `/api/events/publish?message=<msg>`** - Publish a single event
- **POST `/api/events/publish-multiple?count=<n>`** - Publish multiple events

### 4. EventListenerBean (Event Listener)
- Listens for `SimpleEvent` events using `@EventListener`
- Logs event details when events are published
- Demonstrates asynchronous event handling

## Dependencies

### Core Spring Dependencies
- `spring-boot-starter-web` - REST API support
- `spring-boot-starter` - Core Spring Boot functionality
- `spring-context` - Event handling framework

### Additional Libraries
- `lombok` - Boilerplate reduction (getters, setters, logging)
- `jackson-databind` - JSON processing
- `spring-boot-starter-test` - Testing support

### Java Version
- **Java 17** - Latest LTS version

## Prerequisites

- Java 17 or higher
- Maven 3.6.0 or higher
- Git (optional)

## Installation and Setup

### 1. Clone or Navigate to Project
```bash
cd /Users/soumitrav/Documents/archtect-ed/mini-projects/event-driven
```

### 2. Download Dependencies
```bash
mvn clean install
```

### 3. Build the Project
```bash
mvn clean compile
```

### 4. Run the Application
```bash
mvn spring-boot:run
```

Or build and run the JAR:
```bash
mvn clean package
java -jar target/event-driven-1.0.0.jar
```

## API Usage

### Health Check
```bash
curl http://localhost:8083/api/events/health
```

Response:
```
Event-Driven Application is running!
```

### Publish Single Event
```bash
curl -X POST "http://localhost:8083/api/events/publish?message=HelloWorld"
```

Response:
```
Event published successfully: HelloWorld
```

### Publish Multiple Events
```bash
curl -X POST "http://localhost:8083/api/events/publish-multiple?count=5"
```

Response:
```
Published 5 events successfully
```

## Application Configuration

The application is configured via `application.yml`:

```yaml
server:
  port: 8083                    # Server port
  servlet:
    context-path: /            # Root context path

spring:
  application:
    name: event-driven         # Application name
  jmx:
    enabled: true              # JMX monitoring enabled

logging:
  level:
    root: INFO                 # Root logging level
    com.example.eventdriven: DEBUG  # Application-specific debug logging
```

## Building and Packaging

### Build JAR
```bash
mvn clean package
```

This creates `target/event-driven-1.0.0.jar`

### Run JAR
```bash
java -jar target/event-driven-1.0.0.jar
```

## Development

### IDE Setup
1. Open in your favorite IDE (IntelliJ IDEA, Eclipse, VS Code)
2. Maven will auto-download dependencies
3. Configure IDE to use Java 17
4. Import as Maven project

### Adding New Events
1. Create a new event class extending `ApplicationEvent` in the `event` package
2. Add `@EventListener` method in a component to handle the event
3. Use `ApplicationEventPublisher` in a component to publish the event

### Adding New Listeners
1. Create a new `@Component` class
2. Add `@EventListener` method for the event type you want to handle
3. Spring will automatically wire and invoke the listener

## Troubleshooting

### Port Already in Use
If port 8083 is already in use, modify `application.yml`:
```yaml
server:
  port: 8084  # or another available port
```

### Maven Build Fails
```bash
mvn clean install -U  # Force update dependencies
```

### Java Version Mismatch
Ensure you're using Java 17:
```bash
java -version
```

## Next Steps

1. Add async event handling with `@Async`
2. Implement custom event dispatching strategies
3. Add database persistence for event audit logging
4. Implement event replay functionality
5. Add message queue integration (Kafka, RabbitMQ)

## References

- [Spring Events Documentation](https://docs.spring.io/spring-framework/docs/current/reference/html/core.html#context-functionality-events)
- [Spring Boot Reference Guide](https://docs.spring.io/spring-boot/docs/current/reference/htmlsingle/)
- [Maven Documentation](https://maven.apache.org/guides/)

## License

This project is part of the architecture education series.

