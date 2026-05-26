# Project Agents Guide: Random Words API

This document provides an overview of the Random Words API project for AI agents and developers.

## Project Overview
A Spring Boot application that provides a RESTful API for generating and retrieving random words.

## Key Components

### 1. Controller: `RandomWordController`
- **Path**: `src/main/java/com/example/randomwords/controller/RandomWordController.java`
- **Base URL**: `/api/words`
- **Endpoints**:
    - `GET /random`: Generates random words. Accepts a `count` parameter (1-1000).
    - `GET /all`: Returns all available words in the system.
    - `GET /health`: Health check endpoint.

### 2. Service: `RandomWordService`
- **Path**: `src/main/java/com/example/randomwords/service/RandomWordService.java`
- **Responsibility**: Contains the logic for word generation and maintains the static list of available words.

### 3. Application Entry Point
- **Path**: `src/main/java/com/example/randomwords/RandomWordsApplication.java`

## Technical Stack
- **Java Version**: 21
- **Framework**: Spring Boot 3.1.0
- **Documentation**: SpringDoc OpenAPI (Swagger UI)
- **Build Tool**: Maven

## Development Guide for Agents

### Adding New Words
To add new words to the system, modify the `WORD_LIST` in `RandomWordService.java`.

### Modifying API Behavior
- Validation logic for the `count` parameter is handled in both the `RandomWordService` (logic) and `RandomWordController` (exception handling).
- API documentation is managed via Swagger annotations in the `RandomWordController`.

### Running the Application
Use Maven to run the application:
```bash
mvn spring-boot:run
```

### API Documentation
Once running, the Swagger UI is typically available at:
`http://localhost:8080/swagger-ui/index.html`

