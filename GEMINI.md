# GEMINI.md

## Project Overview

This is a Java Spring Boot application that provides a simple REST API. It uses Gradle for dependency management and is written in Java 21. The application has two endpoints: a GET endpoint to retrieve a user's name and a POST endpoint to create a consumer and list their books. It uses Lombok for boilerplate code reduction and DTOs for data transfer.

## Building and Running

The project can be built and run using the Gradle wrapper.

*   **Build:** `./gradlew build`
*   **Run:** `./gradlew bootRun`
*   **Test:** `./gradlew test`

## Development Conventions

*   The project follows a standard Spring Boot project structure.
*   It uses DTOs to transfer data between the controller and the client.
*   Lombok is used to reduce boilerplate code.
*   The code is organized into `application`, `domain`, and `infra` packages.
