# REST API Documentation - EventController

## Overview
The EventController provides REST API endpoints for publishing and managing events in an event-driven architecture.

**Base URL:** `http://localhost:8083/api/events`

---

## Endpoints

### 1. Health Check Endpoint

**Endpoint:** `GET /api/events/health`

**Description:** Check if the application is running and healthy.

**Request:**
```bash
curl http://localhost:8083/api/events/health
```

**Response:**
```
Status: 200 OK
Body: "Event-Driven Application is running!"
```

**Example:**
```bash
$ curl http://localhost:8083/api/events/health
Event-Driven Application is running!
```

---

### 2. Publish Single Event

**Endpoint:** `POST /api/events/publish`

**Description:** Publish a single event with a custom message.

**Parameters:**
- `message` (String, Optional) - Event message. Default: "Hello Event"

**Request:**
```bash
curl -X POST "http://localhost:8083/api/events/publish?message=YourMessage"
```

**Response:**
```
Status: 200 OK
Body: "Event published successfully: YourMessage"
```

**Examples:**

Example 1: With custom message
```bash
$ curl -X POST "http://localhost:8083/api/events/publish?message=TestEvent"
Event published successfully: TestEvent
```

Example 2: With another message
```bash
$ curl -X POST "http://localhost:8083/api/events/publish?message=HelloSpringBoot"
Event published successfully: HelloSpringBoot
```

Example 3: With default message
```bash
$ curl -X POST "http://localhost:8083/api/events/publish"
Event published successfully: Hello Event
```

---

### 3. Publish Multiple Events

**Endpoint:** `POST /api/events/publish-multiple`

**Description:** Publish multiple events in sequence.

**Parameters:**
- `count` (Integer, Optional) - Number of events to publish. Default: 3

**Request:**
```bash
curl -X POST "http://localhost:8083/api/events/publish-multiple?count=N"
```

**Response:**
```
Status: 200 OK
Body: "Published N events successfully"
```

**Examples:**

Example 1: Publish 3 events (default)
```bash
$ curl -X POST "http://localhost:8083/api/events/publish-multiple"
Published 3 events successfully
```

Example 2: Publish 5 events
```bash
$ curl -X POST "http://localhost:8083/api/events/publish-multiple?count=5"
Published 5 events successfully
```

Example 3: Publish 10 events
```bash
$ curl -X POST "http://localhost:8083/api/events/publish-multiple?count=10"
Published 10 events successfully
```

---

## Complete cURL Command Reference

### Quick Test All Endpoints

```bash
# 1. Health Check
curl http://localhost:8083/api/events/health

# 2. Publish Single Event
curl -X POST "http://localhost:8083/api/events/publish?message=Test1"

# 3. Publish with Different Message
curl -X POST "http://localhost:8083/api/events/publish?message=Test2"

# 4. Publish Multiple (5 events)
curl -X POST "http://localhost:8083/api/events/publish-multiple?count=5"

# 5. Publish with Default Message
curl -X POST "http://localhost:8083/api/events/publish"

# 6. Publish Multiple (3 events - default)
curl -X POST "http://localhost:8083/api/events/publish-multiple"
```

---

## Using HTTP Client in IntelliJ IDEA

1. **Create a file:** `api-tests.http` in project root
2. **Add test requests:** Copy the examples below
3. **Run requests:** Click "Run" link next to each request
4. **View responses:** Results displayed in right panel

### Sample HTTP Client File
```http
### Health Check
GET http://localhost:8083/api/events/health

### Publish Single Event
POST http://localhost:8083/api/events/publish?message=TestEvent

### Publish Multiple Events
POST http://localhost:8083/api/events/publish-multiple?count=5
```

---

## Using Postman

### Import Collection

1. **Create new collection:** "EventDriven API"
2. **Add requests:**

**Request 1: Health Check**
- Method: GET
- URL: `http://localhost:8083/api/events/health`

**Request 2: Publish Single**
- Method: POST
- URL: `http://localhost:8083/api/events/publish?message=TestEvent`

**Request 3: Publish Multiple**
- Method: POST
- URL: `http://localhost:8083/api/events/publish-multiple?count=5`

---

## Response Examples

### Success Response (Health Check)
```json
Status: 200 OK
"Event-Driven Application is running!"
```

### Success Response (Publish Single)
```json
Status: 200 OK
"Event published successfully: TestEvent"
```

### Success Response (Publish Multiple)
```json
Status: 200 OK
"Published 5 events successfully"
```

---

## Event Flow

When you call any publish endpoint:

1. **Controller receives request**
   - EventController.publishEvent() or publishMultipleEvents()

2. **Event is created**
   - SimpleEvent object instantiated with message

3. **Event is published**
   - ApplicationEventPublisher.publishEvent()

4. **Listener is notified**
   - EventListenerBean.onSimpleEvent() is triggered

5. **Event is logged**
   - Logs appear in application console

---

## Testing Steps

### Step 1: Start the Application
```bash
cd /Users/soumitrav/Documents/archtect-ed/mini-projects/event-driven
mvn spring-boot:run
```

### Step 2: Wait for Startup
Look for log message:
```
Started EventDrivenApplication in X.XXX seconds
```

### Step 3: Test Endpoints

**In another terminal:**

```bash
# Test health
curl http://localhost:8083/api/events/health

# Test publish
curl -X POST "http://localhost:8083/api/events/publish?message=MyTest"

# Test multiple
curl -X POST "http://localhost:8083/api/events/publish-multiple?count=3"
```

### Step 4: View Application Logs

In the terminal running the application, you should see:
```
INFO  - Event received: MyTest
INFO  - Event timestamp: 1704528000000
INFO  - Processing event: SimpleEvent{message='MyTest', timestamp=1704528000000}
```

---

## Error Handling

### Application Not Running
```
Error: Connection refused
```
**Solution:** Start application with `mvn spring-boot:run`

### Wrong Port
```
Error: Connection refused on port 8083
```
**Solution:** Check `application.yml` for correct port configuration

### Invalid Request
```
Status: 400 Bad Request
```
**Solution:** Verify query parameters are correct

---

## API Summary Table

| Endpoint | Method | Purpose | Parameters |
|----------|--------|---------|------------|
| `/health` | GET | Health check | None |
| `/publish` | POST | Publish single event | `message` (optional) |
| `/publish-multiple` | POST | Publish multiple events | `count` (optional) |

---

## Testing Automation Script

A bash script has been created: `test-api.sh`

**To run:**
```bash
chmod +x test-api.sh
./test-api.sh
```

This will:
1. Check if application is running
2. Execute all endpoint tests
3. Display results in colored output

---

## Notes

- Default message: "Hello Event"
- Default count: 3 events
- Base URL: `http://localhost:8083/api/events`
- All responses are plain text (not JSON in this implementation)
- Events are processed asynchronously by the listener

---

**Last Updated:** January 6, 2026
**Status:** ✅ Ready to Test

