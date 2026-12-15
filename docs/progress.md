# StockFlow Development Progress

## Project Timeline

- Started: December 11, 2026
- Resumed: December 15, 2026
- Current milestone: Day 1 completed

## Technical Decisions

- Architecture: Modular monolith
- Java: 21 LTS
- Spring Boot: 4.2.0
- Build tool: Maven
- Database: PostgreSQL 17
- Database migrations: Flyway
- Base package: com.stockflow
- Frontend: React and TypeScript
- Backend port: 8080
- PostgreSQL host port: 5433
- PostgreSQL container port: 5432
- Git branch: main

## Day 1 - Project Foundation

- [x] Verify development environment
- [x] Configure Java 21 and Maven
- [x] Install Node.js and npm
- [x] Verify Docker
- [x] Initialize Git repository
- [x] Generate Spring Boot project
- [x] Compile backend successfully
- [x] Configure PostgreSQL with Docker Compose
- [x] Configure environment variables
- [x] Establish database connection
- [x] Initialize Flyway
- [x] Start Spring Boot application
- [x] Pass application context test
- [x] Verify HTTP health endpoint
- [x] Create README and progress log
- [x] Create initial Git commit
- [x] Push project to GitHub

## Issues Resolved

### PostgreSQL Port Conflict

Port 5432 was already occupied by a local PostgreSQL
instance. StockFlow now uses host port 5433 while
retaining port 5432 inside the Docker container.

## Test Results

- Tests run: 1
- Failures: 0
- Errors: 0
- Skipped: 0
- Build: SUCCESS

## Next Milestone

Day 2 - Database schema, Flyway migrations,
Java entities and initial seed data.
