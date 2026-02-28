# Reqres API Automation

## Tech Stack
- Java
- RestAssured
- TestNG
- Extent Reports
- JSON Schema Validation

## Features
- Positive & Negative Test Cases
- Invalid Page Edge Case Testing
- Environment Variable Configuration (.env)
- HTML Reporting with Extent
- Clean Framework Structure

## Test Coverage
- GET /users/{id}
- GET /users?page=2
- Invalid Page Handling
- Not Found Scenario

## How to Run
gradlew clean test

## After execution, open:
build/extent-report.html

project-folder/
├── src/
├── build/
│    └── extent-report.html  ← ini report-nya
├── build.gradle