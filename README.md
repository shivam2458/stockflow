# StockFlow

Multi-Store Inventory & Operations Platform

## Overview

StockFlow is a full-stack inventory management platform
designed to manage products, inventory, stock transfers,
and sales across multiple retail stores.

The project focuses on transactional consistency,
concurrent inventory operations, role-based access,
and maintainable software architecture.

## Technology Stack

- Java 21
- Spring Boot 4.2.0
- Spring Data JPA / Hibernate
- PostgreSQL 17
- Flyway
- Maven
- React and TypeScript (planned)
- Docker Compose
- JUnit and Mockito
- Git and GitHub

## Planned Features

- Product and store management
- Multi-store inventory tracking
- Inventory adjustments and movement history
- Transactional stock transfers
- Sales processing
- Concurrent stock deduction
- Role-based authentication and authorization
- Inventory and operations dashboard

## Project Structure

    stockflow/
    ├── backend/
    ├── frontend/          (planned)
    ├── docs/
    ├── scripts/
    ├── docker-compose.yml
    ├── .env.example
    └── README.md

## Local Development

### Prerequisites

- Java 21
- Maven
- Docker Desktop
- Node.js 24

### Environment Configuration

Copy the example environment file:

```bash
cp .env.example .env
```

Replace the placeholder database password in .env
with a strong local password before starting PostgreSQL.

Never commit the .env file.

### Start PostgreSQL

```bash
docker compose up -d
```

PostgreSQL is available locally on port 5433.

### Start the Backend

From the project root:

```bash
set -a
source .env
set +a
cd backend
mvn spring-boot:run
```

### Health Endpoint

http://127.0.0.1:8080/actuator/health

### Run Tests

From the project root:

```bash
set -a
source .env
set +a
cd backend
mvn test
```

The PostgreSQL container must be running.

## Development Status

Currently under active development.

The initial backend foundation, database connectivity,
and application context test are implemented.

Authentication and business features are not yet
implemented. The application is for local development.

## Author

Shivam Patel

## Development Status

StockFlow is currently under active development.

| Milestone | Status |
|---|---|
| Project foundation | Complete |
| Database and persistence | Complete |
| Authentication and authorization | Upcoming |
| Product and store management | Upcoming |
| Inventory management | Upcoming |
| Stock transfers | Upcoming |
| Sales processing | Upcoming |
| Dashboard and frontend | Upcoming |
| Deployment and final testing | Upcoming |

## Database Documentation

See [Database Architecture](docs/database.md) for the
database design, entity relationships, persistence layer,
and testing information.

See [Development Progress](docs/progress.md) for the
implementation history.
