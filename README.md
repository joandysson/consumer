# Consumer Application

This is a simple Spring Boot application that provides a REST API for managing users and their associated books. It allows for creating, retrieving, updating, and deleting user information.

## Technologies Used

*   **Java 21**: The primary programming language.
*   **Spring Boot**: Framework for building stand-alone, production-grade Spring applications.
*   **Gradle**: Dependency management and build automation tool.
*   **Lombok**: Library to reduce boilerplate code (e.g., getters, setters, constructors).
*   **DTOs (Data Transfer Objects)**: Used for transferring data between the client and the server.
*   **PostgreSQL**: Relational database used for data persistence.
*   **Docker/Docker Compose**: For containerization and easy deployment.

## Getting Started

To run this application, you need Java 21 and Gradle installed, or you can use Docker.

### Prerequisites

*   Java 21
*   Gradle (optional, if not using the wrapper)
*   Docker and Docker Compose (if running via Docker)

### Build

To build the application:

```bash
./gradlew build
```

### Run

To run the application directly:

```bash
./gradlew bootRun
```

### Test

To run the tests:

```bash
./gradlew test
```

## API Endpoints

The application exposes the following REST API endpoints:

*   **`POST /users`**: Create a new user.
    *   Request Body: `UserRequestDTO` (name, email, password)
    *   Response: `UserResponseDTO`
*   **`GET /users/{id}`**: Retrieve a user by their ID.
    *   Response: `UserResponseDTO`
*   **`GET /users`**: Retrieve all users.
    *   Response: List of `UserResponseDTO`
*   **`PUT /users/{id}`**: Update an existing user by their ID.
    *   Request Body: `UserRequestDTO` (name, email, password)
    *   Response: `UserResponseDTO`
*   **`DELETE /users/{id}`**: Delete a user by their ID.
    *   Response: No Content (204)

## Docker Setup

The application can be run using Docker Compose, which will also set up a PostgreSQL database.

1.  **Environment Variables**: Create a `.env` file in the project root directory based on `.env.example`.
    ```bash
    cp .env.example .env
    ```
    Edit the `.env` file with your desired configurations (e.g., database credentials, server port).

2.  **Build and Run with Docker Compose**:
    ```bash
    docker-compose up --build
    ```
    This command will build the Docker images (if not already built) and start the application and PostgreSQL containers.

## Environment Variables

The application uses environment variables for configuration, primarily for database connection and server settings. An `.env.example` file is provided as a template. Copy it to `.env` and fill in the values:

```
SPRING_APPLICATION_NAME=consumer-app
SERVER_PORT=8080

DB_HOST=localhost
DB_PORT=5432
DB_NAME=consumer_db
DB_USER=user
DB_PASSWORD=password

SECURITY_USER_USERNAME=admin
SECURITY_USER_PASSWORD=password
```

## Makefile Commands

A `Makefile` is provided for convenience to wrap common Gradle commands:

*   **`make build`**: Builds the application.
*   **`make bootRun`**: Runs the application.
