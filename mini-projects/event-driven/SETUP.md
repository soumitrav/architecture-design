# Spring Boot Event-Driven Application - Setup Guide

## Overview

This guide provides complete instructions for setting up and running the Spring Boot Event-Driven Application. The application demonstrates event-driven architecture patterns using Spring's built-in event mechanism.

## Directory Structure

```
event-driven/
├── pom.xml                                  # Maven Project Object Model
├── README.md                                # Application documentation
├── SETUP.md                                 # This file
├── ARCHITECTURE.md                          # Architecture details
└── src/
    ├── main/
    │   ├── java/com/example/eventdriven/
    │   │   ├── EventDrivenApplication.java  # Spring Boot entry point
    │   │   ├── controller/
    │   │   │   └── EventController.java     # REST API endpoints
    │   │   ├── event/
    │   │   │   └── SimpleEvent.java         # Custom event class
    │   │   └── listener/
    │   │       └── EventListenerBean.java   # Event listener component
    │   └── resources/
    │       └── application.yml              # Application properties
    └── test/
        └── java/                            # Unit tests (optional)
```

## System Requirements

| Requirement | Version | Details |
|------------|---------|---------|
| Java | 17+ | LTS version, required for Spring Boot 3.1.5 |
| Maven | 3.6.0+ | Build tool and dependency manager |
| macOS | 10.15+ | Operating system (user is on macOS) |

## Installation Steps

### Step 1: Install Java 17

If not already installed, download from [Oracle JDK](https://www.oracle.com/java/technologies/downloads/#java17) or use Homebrew:

```bash
brew install openjdk@17
```

Verify installation:
```bash
java -version
```

### Step 2: Install Maven

Using Homebrew:
```bash
brew install maven
```

Verify installation:
```bash
mvn -version
```

### Step 3: Navigate to Project Directory

```bash
cd /Users/soumitrav/Documents/archtect-ed/mini-projects/event-driven
```

### Step 4: Download Dependencies

Maven will download all required dependencies from the repository:

```bash
mvn clean install
```

This may take several minutes on first run.

### Step 5: Build the Application

```bash
mvn clean compile
```

Or package into a runnable JAR:

```bash
mvn clean package
```

## Running the Application

### Method 1: Using Maven Spring Boot Plugin (Development)

```bash
mvn spring-boot:run
```

Expected output (last few lines):
```
INFO 12345 --- [main] c.e.eventdriven.EventDrivenApplication : Started EventDrivenApplication
```

### Method 2: Running JAR File (Production)

```bash
# Build first
mvn clean package

# Then run
java -jar target/event-driven-1.0.0.jar
```

### Method 3: IDE Integration

**IntelliJ IDEA:**
1. Open project in IntelliJ
2. Right-click on `EventDrivenApplication.java`
3. Select "Run EventDrivenApplication"

**Eclipse/STS:**
1. Right-click on project
2. Select "Run As" → "Spring Boot App"

## Configuration

### Application Port

Default port is **8083**. To change, edit `src/main/resources/application.yml`:

```yaml
server:
  port: 8084  # Change to desired port
```

### Logging Configuration

Edit `application.yml` to adjust logging levels:

```yaml
logging:
  level:
    root: INFO
    com.example.eventdriven: DEBUG
```

## Verifying Installation

Once the application is running, test the endpoints:

### Health Check
```bash
curl http://localhost:8083/api/events/health
```

Expected response:
```
Event-Driven Application is running!
```

### Publish Event
```bash
curl -X POST "http://localhost:8083/api/events/publish?message=TestEvent"
```

Expected response:
```
Event published successfully: TestEvent
```

Check console logs to see the event listener processing the event.

### Publish Multiple Events
```bash
curl -X POST "http://localhost:8083/api/events/publish-multiple?count=3"
```

## Dependencies Explained

### Spring Boot Core
```xml
<dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-web</artifactId>
</dependency>
```
Provides REST API support and embedded Tomcat server.

### Spring Context
```xml
<dependency>
    <groupId>org.springframework</groupId>
    <artifactId>spring-context</artifactId>
</dependency>
```
Required for event handling mechanisms.

### Lombok
```xml
<dependency>
    <groupId>org.projectlombok</groupId>
    <artifactId>lombok</artifactId>
    <optional>true</optional>
</dependency>
```
Reduces boilerplate code for getters, setters, and logging.

### Jackson
```xml
<dependency>
    <groupId>com.fasterxml.jackson.core</groupId>
    <artifactId>jackson-databind</artifactId>
</dependency>
```
JSON serialization/deserialization for REST APIs.

## Project Components

### 1. EventDrivenApplication.java
**Location:** `src/main/java/com/example/eventdriven/EventDrivenApplication.java`

Main Spring Boot application class. Starts the application and enables component scanning.

```java
@SpringBootApplication
public class EventDrivenApplication {
    public static void main(String[] args) {
        SpringApplication.run(EventDrivenApplication.class, args);
    }
}
```

### 2. SimpleEvent.java
**Location:** `src/main/java/com/example/eventdriven/event/SimpleEvent.java`

Custom event class extending `ApplicationEvent`. Used to pass data between event publishers and listeners.

**Key features:**
- Extends `ApplicationEvent` for Spring integration
- Contains `message` and `timestamp` properties
- Uses Lombok annotations for boilerplate reduction

### 3. EventListenerBean.java
**Location:** `src/main/java/com/example/eventdriven/listener/EventListenerBean.java`

Event listener component that processes `SimpleEvent` events.

**Key features:**
- `@Component` for Spring auto-detection
- `@EventListener` for event handling
- `@Slf4j` for logging with Lombok

### 4. EventController.java
**Location:** `src/main/java/com/example/eventdriven/controller/EventController.java`

REST controller for event management.

**Endpoints:**
- `GET /api/events/health` - Health check
- `POST /api/events/publish` - Publish single event
- `POST /api/events/publish-multiple` - Publish multiple events

**Key features:**
- Uses `ApplicationEventPublisher` for event publishing
- REST endpoints for easy testing
- Proper logging and response handling

## Build Process

### Complete Build Sequence

```bash
# Navigate to project
cd /Users/soumitrav/Documents/archtect-ed/mini-projects/event-driven

# Clean previous build artifacts
mvn clean

# Download dependencies
mvn install

# Compile source code
mvn compile

# Run tests (if any)
mvn test

# Package into JAR
mvn package

# Install to local Maven repository
mvn install
```

### Maven Lifecycle Phases

| Phase | Description |
|-------|-------------|
| `clean` | Remove build directory |
| `validate` | Validate project is correct |
| `compile` | Compile source code |
| `test` | Run unit tests |
| `package` | Package compiled code into JAR |
| `install` | Install JAR to local repository |

## Troubleshooting

### Problem: Maven Not Found
```bash
# Install Maven
brew install maven

# Verify installation
mvn -version
```

### Problem: Java 17 Not Found
```bash
# Check installed Java versions
/usr/libexec/java_home -V

# Install Java 17
brew install openjdk@17

# Set JAVA_HOME (add to ~/.zshrc)
export JAVA_HOME=$(/usr/libexec/java_home -v 17)
```

### Problem: Port 8083 Already in Use
Option 1: Change port in `application.yml`
```yaml
server:
  port: 8084
```

Option 2: Kill process on port 8083
```bash
lsof -i :8083
kill -9 <PID>
```

### Problem: Dependencies Not Downloading
```bash
# Force update of dependencies
mvn clean install -U

# Clear Maven cache
rm -rf ~/.m2/repository
mvn clean install
```

### Problem: Compilation Errors
```bash
# Check Java version
java -version

# Check Maven version
mvn -version

# Clean and rebuild
mvn clean compile

# View detailed errors
mvn clean compile -X
```

## IDE Setup

### IntelliJ IDEA

1. **Open Project**
   - File → Open → Select `/Users/soumitrav/Documents/archtect-ed/mini-projects/event-driven`

2. **Configure JDK**
   - File → Project Structure → Project
   - Set SDK to Java 17

3. **Import Maven Project**
   - Right-click on `pom.xml`
   - Select "Add as Maven Project"

4. **Enable Lombok**
   - Preferences → Plugins → Search "Lombok"
   - Install if not present
   - Preferences → Compiler → Annotation Processors → Enable

5. **Run Application**
   - Right-click on `EventDrivenApplication.java`
   - Select "Run"

### Eclipse/Spring Tool Suite

1. File → Import → Existing Maven Projects
2. Select project directory
3. Finish
4. Right-click → Properties → Project Facets
5. Convert to faceted form (if needed)
6. Add Java 17 runtime
7. Right-click → Run As → Maven clean
8. Right-click → Run As → Spring Boot App

## Next Steps

After successfully running the application:

1. **Test the API** using curl or Postman
2. **Review logs** in console to see event processing
3. **Modify code** and restart to test changes
4. **Add more event types** for custom scenarios
5. **Implement persistent listeners** for production use

## Performance Tips

1. **Disable unnecessary logging:** Set root level to WARN
2. **Use async listeners:** Add `@Async` to listener methods
3. **Implement connection pooling:** For database connections
4. **Monitor memory:** Use JVM flags like `-Xmx512m`

## Security Considerations

1. **Input validation:** Validate all incoming parameters
2. **Authentication:** Add Spring Security for API protection
3. **CORS:** Configure CORS for cross-origin requests
4. **Rate limiting:** Implement to prevent abuse

## Additional Resources

- [Spring Framework Events](https://docs.spring.io/spring-framework/docs/current/reference/html/core.html#context-functionality-events)
- [Spring Boot Documentation](https://docs.spring.io/spring-boot/docs/)
- [Maven Documentation](https://maven.apache.org/guides/)
- [Project Lombok](https://projectlombok.org/)

## Support

For issues or questions:
1. Check application logs
2. Review ARCHITECTURE.md for design details
3. Consult Spring documentation
4. Check Maven output for dependency issues

---

**Last Updated:** January 2026
**Spring Boot Version:** 3.1.5
**Java Version:** 17

