# Random Words API

A Spring Boot API for generating random words.

## Project Structure

```
src/
├── com/example/randomwords/
│   ├── RandomWordsApplication.java (Main application class)
│   ├── controller/
│   │   └── RandomWordController.java (REST API endpoints)
│   └── service/
│       └── RandomWordService.java (Business logic)
└── main/resources/
    └── application.properties (Spring Boot configuration)
```

## Getting Started

### Prerequisites
- Java 17 or higher
- Maven 3.6 or higher

### Build the Project

```bash
cd /home/kamal/IdeaProjects/untitled
mvn clean install
```

### Run the Application

```bash
mvn spring-boot:run
```

The API will start on `http://localhost:8080`

## API Endpoints

### 1. Generate Random Words
**Endpoint:** `GET /api/words/random?count=5`

**Parameters:**
- `count` (optional): Number of random words to generate (default: 1, max: 1000)

**Example:**
```bash
curl "http://localhost:8080/api/words/random?count=5"
```

**Response:**
```json
{
  "success": true,
  "count": 5,
  "words": ["apple", "mountain", "forest", "ocean", "butterfly"]
}
```

### 2. Get All Available Words
**Endpoint:** `GET /api/words/all`

**Example:**
```bash
curl "http://localhost:8080/api/words/all"
```

**Response:**
```json
{
  "success": true,
  "count": 33,
  "words": ["apple", "banana", "cherry", ...]
}
```

### 3. Health Check
**Endpoint:** `GET /api/words/health`

**Example:**
```bash
curl "http://localhost:8080/api/words/health"
```

**Response:**
```json
{
  "status": "UP",
  "message": "Random Words API is running"
}
```

## Features

- ✅ Generate random words with customizable count
- ✅ Retrieve all available words
- ✅ Input validation (count must be between 1 and 1000)
- ✅ REST API with JSON responses
- ✅ Health check endpoint
- ✅ Error handling with descriptive messages

## Dependencies

- Spring Boot 3.1.0
- Spring Boot Starter Web

## Configuration

Server port can be changed in `src/main/resources/application.properties`:

```properties
server.port=8080
```

## License

MIT

