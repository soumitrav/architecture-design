#!/bin/bash

# REST API Testing Script for Event-Driven Application
# Application runs on: http://localhost:8083

echo "=========================================="
echo "Event-Driven Application - REST API Tests"
echo "=========================================="
echo ""

# Color codes for output
GREEN='\033[0;32m'
BLUE='\033[0;34m'
RED='\033[0;31m'
YELLOW='\033[1;33m'
NC='\033[0m' # No Color

# Check if application is running
echo -e "${BLUE}Checking if application is running on port 8083...${NC}"
if ! nc -z localhost 8083 2>/dev/null; then
    echo -e "${RED}❌ Application is not running on port 8083${NC}"
    echo ""
    echo "Start the application with:"
    echo "  cd /Users/soumitrav/Documents/archtect-ed/mini-projects/event-driven"
    echo "  mvn spring-boot:run"
    echo ""
    exit 1
fi

echo -e "${GREEN}✅ Application is running!${NC}"
echo ""

# Test 1: Health Check
echo -e "${BLUE}TEST 1: Health Check${NC}"
echo "Command: curl http://localhost:8083/api/events/health"
echo "---"
RESPONSE=$(curl -s http://localhost:8083/api/events/health)
echo "Response: $RESPONSE"
echo ""

# Test 2: Publish Single Event
echo -e "${BLUE}TEST 2: Publish Single Event${NC}"
echo "Command: curl -X POST 'http://localhost:8083/api/events/publish?message=TestEvent'"
echo "---"
RESPONSE=$(curl -s -X POST "http://localhost:8083/api/events/publish?message=TestEvent")
echo "Response: $RESPONSE"
echo ""

# Test 3: Publish with Custom Message
echo -e "${BLUE}TEST 3: Publish with Custom Message${NC}"
echo "Command: curl -X POST 'http://localhost:8083/api/events/publish?message=HelloSpringBoot'"
echo "---"
RESPONSE=$(curl -s -X POST "http://localhost:8083/api/events/publish?message=HelloSpringBoot")
echo "Response: $RESPONSE"
echo ""

# Test 4: Publish Multiple Events
echo -e "${BLUE}TEST 4: Publish Multiple Events (5 events)${NC}"
echo "Command: curl -X POST 'http://localhost:8083/api/events/publish-multiple?count=5'"
echo "---"
RESPONSE=$(curl -s -X POST "http://localhost:8083/api/events/publish-multiple?count=5")
echo "Response: $RESPONSE"
echo ""

# Test 5: Publish with Default Message
echo -e "${BLUE}TEST 5: Publish with Default Message${NC}"
echo "Command: curl -X POST 'http://localhost:8083/api/events/publish'"
echo "---"
RESPONSE=$(curl -s -X POST "http://localhost:8083/api/events/publish")
echo "Response: $RESPONSE"
echo ""

echo -e "${GREEN}=========================================="
echo "All tests completed!"
echo "==========================================${NC}"

