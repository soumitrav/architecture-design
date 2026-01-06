# Quick Reference Guide

## Command Cheat Sheet

### Maven Commands

```bash
# Navigate to project directory
cd /Users/soumitrav/Documents/archtect-ed/mini-projects/event-driven

# Clean build artifacts
mvn clean

# Download dependencies
mvn install

# Compile source code
mvn compile

# Run tests
mvn test

# Package into JAR
mvn package

# Build without tests
mvn clean package -DskipTests

# Run Spring Boot application
mvn spring-boot:run

# Build and run JAR
mvn clean package && java -jar target/event-driven-1.0.0.jar
```

### cURL API Testing

```bash
# Health check
curl http://localhost:8083/api/events/health

# Publish single event
curl -X POST "http://localhost:8083/api/events/publish?message=TestEvent"

# Publish with custom message
curl -X POST "http://localhost:8083/api/events/publish?message=MyCustomEvent"

# Publish multiple events
curl -X POST "http://localhost:8083/api/events/publish-multiple?count=3"

# Publish 10 events
curl -X POST "http://localhost:8083/api/events/publish-multiple?count=10"
```

### Common Issues & Fixes

```bash
# Port 8083 already in use?
lsof -i :8083
kill -9 <PID>

# Maven not found?
brew install maven

# Java 17 not found?
brew install openjdk@17

# Force dependency update
mvn clean install -U

# Clear Maven cache
rm -rf ~/.m2/repository

# Verbose Maven output
mvn clean compile -X

# View Spring Boot logs with details
mvn spring-boot:run -X
```

## File Locations

| File | Location |
|------|----------|
| Main Class | `src/main/java/com/example/eventdriven/EventDrivenApplication.java` |
| REST Controller | `src/main/java/com/example/eventdriven/controller/EventController.java` |
| Event Class | `src/main/java/com/example/eventdriven/event/SimpleEvent.java` |
| Event Listener | `src/main/java/com/example/eventdriven/listener/EventListenerBean.java` |
| Configuration | `src/main/resources/application.yml` |
| Build Config | `pom.xml` |

## Configuration Changes

### Change Server Port
Edit `src/main/resources/application.yml`:
```yaml
server:
  port: 8084
```

### Change Logging Level
Edit `src/main/resources/application.yml`:
```yaml
logging:
  level:
    com.example.eventdriven: DEBUG  # or INFO, WARN, ERROR
```

### Disable JMX
Edit `src/main/resources/application.yml`:
```yaml
spring:
  jmx:
    enabled: false
```

## IDE Shortcuts

### IntelliJ IDEA
- **Run:** Shift + F10
- **Debug:** Shift + F9
- **Build:** Cmd + F9
- **Run with Maven:** Cmd + Shift + X

### Eclipse/STS
- **Run:** Ctrl + F11
- **Debug:** F11
- **Build:** Ctrl + B

## File Structure Overview

```
event-driven/
├── pom.xml                          # Dependencies & build config
├── README.md                        # Full documentation
├── SETUP.md                         # Setup guide
├── SETUP_SUMMARY.md                 # This summary
├── QUICK_REFERENCE.md               # Quick reference
├── .gitignore                       # Git ignore rules
├── ARCHITECTURE.md                  # Architecture details
└── src/
    └── main/
        ├── java/com/example/eventdriven/
        │   ├── EventDrivenApplication.java    # Entry point
        │   ├── controller/
        │   │   └── EventController.java       # API endpoints
        │   ├── event/
        │   │   └── SimpleEvent.java           # Custom event
        │   └── listener/
        │       └── EventListenerBean.java     # Event handler
        └── resources/
            └── application.yml                 # Configuration
```

## Key Dependencies

| Dependency | Purpose |
|-----------|---------|
| spring-boot-starter-web | REST API & Tomcat |
| spring-context | Event handling |
| spring-boot-starter | Core functionality |
| lombok | Boilerplate reduction |
| jackson-databind | JSON processing |

## API Endpoints

| Method | Endpoint | Purpose |
|--------|----------|---------|
| GET | `/api/events/health` | Health check |
| POST | `/api/events/publish` | Publish single event |
| POST | `/api/events/publish-multiple` | Publish multiple events |

## Default Values

| Setting | Value |
|---------|-------|
| Server Port | 8083 |
| Java Version | 17 |
| Spring Boot | 3.1.5 |
| Context Path | / |
| App Name | event-driven |
| Log Level | INFO (root), DEBUG (app) |

## Development Workflow

1. **Start Development**
   ```bash
   mvn spring-boot:run
   ```

2. **Make Code Changes**
   - Edit Java files
   - Spring Boot auto-reloads (if DevTools added)

3. **Test Changes**
   ```bash
   curl http://localhost:8083/api/events/health
   ```

4. **Build for Production**
   ```bash
   mvn clean package
   ```

5. **Deploy**
   ```bash
   java -jar target/event-driven-1.0.0.jar
   ```

## Debugging Tips

### Enable Debug Logging
```bash
mvn spring-boot:run -Dspring-boot.run.arguments="--logging.level.com.example.eventdriven=DEBUG"
```

### View All Spring Beans
```bash
mvn spring-boot:run -Dspring-boot.run.arguments="--debug"
```

### Check Available Endpoints
```bash
mvn spring-boot:run -Dspring-boot.run.arguments="--logging.level.org.springframework.web=DEBUG"
```

## Performance Optimization

### Reduce JAR Size
```bash
mvn clean package -DskipTests
```

### Set JVM Memory
```bash
java -Xmx512m -Xms256m -jar target/event-driven-1.0.0.jar
```

### Profile the Application
```bash
mvn spring-boot:run -Dspring-boot.run.jvmArguments="-XX:+PrintGCDetails"
```

## Useful Resources

- **Maven Central:** https://mvnrepository.com
- **Spring Docs:** https://docs.spring.io
- **Lombok Docs:** https://projectlombok.org
- **Java 17 Docs:** https://docs.oracle.com/en/java/javase/17

---

**Last Updated:** January 6, 2026
**Spring Boot Version:** 3.1.5
**Java Version:** 17

