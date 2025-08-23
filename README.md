# Consumer Application

This is a Java Spring Boot application that provides a simple REST API.

## Building and Running

To build and run the project, use the Gradle wrapper:

*   **Build:** `./gradlew build`
*   **Run:** `./gradlew bootRun`

## API Documentation (Swagger UI)

The API documentation is available via Swagger UI at:

`http://localhost:8080/swagger-ui/index.html`

## API Access Credentials

For accessing protected API endpoints, use the following credentials:

*   **Username:** `admin`
*   **Password:** `password`

**Note:** These credentials are for development and testing purposes only. Do not use them in a production environment.

## Development Conventions

*   The project follows a standard Spring Boot project structure.
*   It uses DTOs to transfer data between the controller and the client.
*   Lombok is used to reduce boilerplate code.
*   The code is organized into `application`, `domain`, and `infra` packages.
