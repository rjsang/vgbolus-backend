# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## Project Overview

VgBolus Backend is a Spring Boot REST API for calculating insulin bolus recommendations based on carbohydrate, protein, and fat content. It implements two medically-sourced calculation methods:

- **Method A (Dual Bolus)**: For high fat (>40g) and high protein (>25g) meals - increases carb equivalent by 32.5% and splits delivery 50/50 over 2.5 hours
- **Warsaw Method**: General protein/fat calculation using (protein + fat calories) ÷ 10 formula with 3-8 hour extended delivery

**⚠️ Important**: This is for educational/demonstration purposes only - never use for actual medical decisions.

## Development Commands

### Build and Run
```bash
# Clean build (skips tests)
mvn clean package -DskipTests

# Run application
mvn spring-boot:run

# Run with Maven wrapper (if available)
./mvnw spring-boot:run
```

### Testing
```bash
# Run all tests
mvn test

# Run specific test class
mvn test -Dtest=ClassName

# Run tests with Maven wrapper
./mvnw test
```

### Docker Development
```bash
# Build and run with docker-compose
docker-compose -f docker-compose.dev.yml up --build

# Run in development mode (with volume mounts)
docker-compose -f docker-compose.dev.yml up
```

### Production Docker Build
```bash
# Build production image
docker build -t vgbolus-backend .

# Run production container
docker run -p 8080:8080 vgbolus-backend
```

## Architecture

### Package Structure
- `com.rjsang.vgbolus`
  - `controller/` - REST endpoints (`/api/bolus`, `/api/warsaw`)
  - `service/` - Business logic for calculation methods
  - `model/` - Request/response DTOs
  - `config/` - OpenAPI configuration

### Key Components

**Controllers** (`controller/`):
- `BolusController`: Method A calculation endpoint at `/api/bolus/calculate`
- `WarsawController`: Warsaw method endpoint at `/api/warsaw/calculate`
- Both validate inputs (no negative values) and delegate to services

**Services** (`service/`):
- `BolusCalculationService`: Implements Method A dual bolus logic
- `WarsawCalculationService`: Implements Warsaw method with calorie-based calculations

**Models** (`model/`):
- `BolusRequest`/`WarsawRequest`: Input DTOs with carbs/fat/protein grams
- `BolusResponse`: Unified output with upfront/extended carbs and duration

### API Endpoints

- `GET /hello` - Health check
- `POST /api/bolus/calculate` - Method A calculation
- `POST /api/warsaw/calculate` - Warsaw method calculation
- `GET /swagger-ui.html` - Interactive API documentation
- `GET /v3/api-docs` - OpenAPI spec

### Configuration

- **Port**: 8080 (default Spring Boot)
- **Profiles**: `dev` profile available for development
- **OpenAPI**: Comprehensive documentation in `openapi.yaml` and auto-generated at runtime
- **Java Version**: 17
- **Spring Boot Version**: 3.1.0

## Development Notes

- No test files exist yet - tests should be created in `src/test/java/`
- Maven is used for dependency management
- Spring DevTools included for hot reloading
- OpenAPI/Swagger UI available for API testing
- Input validation handled at controller level
- All calculations round to 1 decimal place
- Both services return same `BolusResponse` format for consistency