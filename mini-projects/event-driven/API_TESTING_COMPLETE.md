# REST API Testing - Complete Guide

## 📌 Quick Start

Your Spring Boot application is running on **port 8083** with **3 REST endpoints**:

### Test Now (Copy & Paste)
```bash
# Test 1: Health Check
curl http://localhost:8083/api/events/health

# Test 2: Publish Event
curl -X POST "http://localhost:8083/api/events/publish?message=TestEvent"

# Test 3: Publish Multiple
curl -X POST "http://localhost:8083/api/events/publish-multiple?count=5"
```

---

## 🎯 Three Ways to Test

### Method 1️⃣: cURL Commands (Easiest)
Simply copy and paste the commands above in your terminal.

**No setup needed!** Just run the commands directly.

---

### Method 2️⃣: Bash Script (Automated)
We've created `test-api.sh` for automated testing.

**Run:**
```bash
cd /Users/soumitrav/Documents/archtect-ed/mini-projects/event-driven
chmod +x test-api.sh
./test-api.sh
```

**Features:**
- ✅ Checks if application is running
- ✅ Tests all 3 endpoints automatically
- ✅ Color-coded output
- ✅ Shows all responses

---

### Method 3️⃣: IntelliJ HTTP Client (Most Convenient)
We've created `api-tests.http` for IntelliJ IDEA.

**Steps:**
1. Open the project in IntelliJ IDEA
2. Open file: `api-tests.http`
3. Click the green "Run" triangle next to any request
4. View response in the right panel

**Features:**
- ✅ Built into IntelliJ
- ✅ No need for terminal
- ✅ 9 different test requests
- ✅ Easy to modify and re-run

---

## 📂 Test Files Created

### 1. **test-api.sh**
**Type:** Bash Script
**Location:** `/mini-projects/event-driven/test-api.sh`
**Size:** ~75 lines
**Usage:** `./test-api.sh`

**What it tests:**
- Health check
- Publish single event
- Publish with custom message
- Publish multiple events (5)
- Publish with default message

---

### 2. **api-tests.http**
**Type:** HTTP Client File (IntelliJ)
**Location:** `/mini-projects/event-driven/api-tests.http`
**Size:** ~40 lines
**Usage:** Click "Run" in IntelliJ

**Tests Included:**
- Test 1: Health Check
- Test 2: Publish Single Event
- Test 3: Publish with Custom Message
- Test 4: Publish Another Message
- Test 5: Publish Multiple (3 events)
- Test 6: Publish Multiple (5 events)
- Test 7: Publish Multiple (10 events)
- Test 8: Publish with Default Message
- Test 9: Publish Multiple Default Count

---

### 3. **http-client.env.json**
**Type:** Environment Configuration
**Location:** `/mini-projects/event-driven/http-client.env.json`
**Size:** ~15 lines
**Usage:** Used by IntelliJ HTTP Client

**Environments:**
- dev: localhost:8083
- prod: For future deployment

---

### 4. **REST_API_GUIDE.md**
**Type:** Documentation
**Location:** `/mini-projects/event-driven/REST_API_GUIDE.md`
**Size:** ~300 lines
**Usage:** Reference guide

**Includes:**
- Full API documentation
- cURL examples for each endpoint
- Postman setup instructions
- Response examples
- Error handling
- Testing steps

---

## 🔍 REST Endpoints Overview

### Endpoint 1: GET /api/events/health
**Purpose:** Health check
**cURL:**
```bash
curl http://localhost:8083/api/events/health
```
**Response:**
```
Event-Driven Application is running!
```

---

### Endpoint 2: POST /api/events/publish
**Purpose:** Publish single event
**Parameters:**
- `message` (optional, default: "Hello Event")

**cURL Examples:**
```bash
# With message
curl -X POST "http://localhost:8083/api/events/publish?message=TestEvent"

# With different message
curl -X POST "http://localhost:8083/api/events/publish?message=HelloWorld"

# With default message
curl -X POST "http://localhost:8083/api/events/publish"
```

**Response:**
```
Event published successfully: TestEvent
```

---

### Endpoint 3: POST /api/events/publish-multiple
**Purpose:** Publish multiple events
**Parameters:**
- `count` (optional, default: 3)

**cURL Examples:**
```bash
# Publish 5 events
curl -X POST "http://localhost:8083/api/events/publish-multiple?count=5"

# Publish 10 events
curl -X POST "http://localhost:8083/api/events/publish-multiple?count=10"

# With default count (3)
curl -X POST "http://localhost:8083/api/events/publish-multiple"
```

**Response:**
```
Published 5 events successfully
```

---

## 🚀 Execution Examples

### Example 1: Test Everything Quickly
```bash
# Copy this entire block and paste in terminal

# Health check
curl http://localhost:8083/api/events/health

# Publish single
curl -X POST "http://localhost:8083/api/events/publish?message=Test1"

# Publish multiple
curl -X POST "http://localhost:8083/api/events/publish-multiple?count=5"
```

---

### Example 2: Test with Different Messages
```bash
# Event 1
curl -X POST "http://localhost:8083/api/events/publish?message=Event1"

# Event 2
curl -X POST "http://localhost:8083/api/events/publish?message=Event2"

# Event 3
curl -X POST "http://localhost:8083/api/events/publish?message=Event3"
```

---

### Example 3: Load Testing (Many Events)
```bash
# Publish 50 events
curl -X POST "http://localhost:8083/api/events/publish-multiple?count=50"

# Publish 100 events
curl -X POST "http://localhost:8083/api/events/publish-multiple?count=100"
```

---

## 🔍 Monitoring Application Logs

When you execute curl commands, watch the application console for:

```
INFO  - Publishing event with message: TestEvent
INFO  - Publishing 5 events
INFO  - Event received: TestEvent
INFO  - Event timestamp: 1704528000000
INFO  - Processing event: SimpleEvent{message='TestEvent', timestamp=1704528000000}
```

This shows:
1. Event was published
2. Event was received by listener
3. Event was processed successfully

---

## ⚡ Quick Reference

| What | Command |
|------|---------|
| Health check | `curl http://localhost:8083/api/events/health` |
| Publish 1 event | `curl -X POST "http://localhost:8083/api/events/publish?message=Test"` |
| Publish 5 events | `curl -X POST "http://localhost:8083/api/events/publish-multiple?count=5"` |
| Run auto tests | `./test-api.sh` |
| Open HTTP client | Open `api-tests.http` in IntelliJ |

---

## 📋 Complete Testing Checklist

- [ ] Application running on port 8083
- [ ] Tested health endpoint (GET)
- [ ] Published single event with message (POST)
- [ ] Published multiple events (POST)
- [ ] Verified responses in console
- [ ] Checked application logs for events
- [ ] Ran bash script (optional)
- [ ] Tested in IntelliJ HTTP client (optional)

---

## 🎯 Expected Results

When everything works correctly:

1. **cURL returns response** immediately
2. **Application logs show** event processing
3. **Listener is triggered** for each event
4. **No errors** in console

---

## 📞 Troubleshooting

### "Connection refused"
**Cause:** Application not running
**Fix:** 
```bash
cd /Users/soumitrav/Documents/archtect-ed/mini-projects/event-driven
mvn spring-boot:run
```

### "Command not found: curl"
**Cause:** curl not installed
**Fix:** Install via Homebrew
```bash
brew install curl
```

### Response is empty
**Cause:** Application might be still starting
**Fix:** Wait a few seconds and try again

---

## 🎉 Summary

You have **3 fully functional REST endpoints** that are ready to test:

✅ **GET /api/events/health** - Health check
✅ **POST /api/events/publish** - Publish single event
✅ **POST /api/events/publish-multiple** - Publish multiple events

**3 testing methods available:**
1. cURL commands (direct)
2. Bash script (automated)
3. IntelliJ HTTP Client (convenient)

---

## 📌 Files Summary

| File | Type | Purpose |
|------|------|---------|
| test-api.sh | Script | Automated testing |
| api-tests.http | HTTP Client | IntelliJ integration |
| http-client.env.json | Config | Environment setup |
| REST_API_GUIDE.md | Docs | Complete reference |
| API_TESTING_COMPLETE.md | Docs | This file |

---

**Status:** ✅ All REST endpoints are functional and ready for execution!

Start testing now with any of the methods above!

