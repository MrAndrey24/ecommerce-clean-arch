Clean Architecture - Java Spring Boot

Overview

This project demonstrates a Clean Architecture approach implemented in Java using Spring Boot. It provides CRUD operations for domain entities and separates concerns into layered packages (domain, application/use-cases, infrastructure, presentation).

Key technologies

- Java 25 (Corretto)
- Spring Boot 4
- Spring Data JPA
- Spring Security
- PostgreSQL
- JJWT (JSON Web Tokens)
- Lombok
- MapStruct (compile-time DTO mapping)
- Jakarta Validation (request validation)
- Gradle
- Docker & Docker Compose

Repository structure (high level)

- src/main/java/io/github/mrandrey24/clean/architecture
  - domain: core business models and interfaces
  - application: use-cases, services orchestrating domain logic
  - infrastruture: adapters, DTOs, repositories (persistence), controllers
  - config: application configuration (security, persistence)
- src/test: unit and integration tests
- build.gradle: Gradle build and dependency management
- Dockerfile: container image for running the app
- docker-compose.yml: local dev stack (app + postgres)

Architecture

The code follows Clean Architecture principles: inner layers (domain) are independent of frameworks and external concerns. Application layer implements use-cases that orchestrate domain entities. Infrastructure layer provides adapters for persistence (JPA repositories), web controllers, and DTOs for API boundaries.

Building and running

1. Build the jar: ./gradlew clean bootJar
2. Run with Docker Compose: docker-compose up --build

Configuration

Sensitive values (DB credentials, JWT secrets) should be provided via environment variables or Docker secrets in production. The provided docker-compose.yml is for local development only.

Notes

- The Dockerfile expects the fat jar to be present in build/libs. The Docker Compose service will build the image using that jar.
- Adjust Java toolchain in build.gradle if targeting a different JDK version.
