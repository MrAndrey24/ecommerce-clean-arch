# Clean Architecture - Java Spring Boot

## Overview

This project demonstrates a Clean Architecture approach implemented in Java using Spring Boot. It provides CRUD operations for domain entities and separates concerns into layered packages (domain, application, infrastructure).

## Key Technologies

- Java 25 (Amazon Corretto)
- Spring Boot 4.0.1
- Spring Data JPA
- Spring Security
- Spring Security Test
- PostgreSQL 15
- JJWT 0.12.6 (JSON Web Tokens)
- Lombok
- MapStruct 1.6.3 (compile-time DTO mapping)
- Jakarta Validation (request validation)
- Testcontainers 1.20.4 (PostgreSQL + JUnit Jupiter)
- JUnit Platform (test launcher)
- Gradle 9.1
- Docker & Docker Compose

## Repository Structure

```
src/main/java/io/github/mrandrey24/clean/architecture
├── domain/            # JPA-annotated entities + enums (RoleEnum)
├── application/       # Repository interfaces/implementations + DataSource wrappers
├── infrastruture/     # Controllers, DTOs, mappers, security, config, seeders

src/test/java/io/github/mrandrey24/clean/architecture
├── unit/              # Pure unit tests (mappers, JwtService, GlobalExceptionHandler)
├── repository/        # Repository integration tests (shared PostgreSQL container)
```

## Architecture

The code follows Clean Architecture principles: inner layers (domain) are independent of frameworks and external concerns. The application layer implements use-cases that orchestrate domain entities. The infrastructure layer provides adapters for persistence (JPA repositories), web controllers, and DTOs for API boundaries.

### Layer Dependencies

```
domain  →  application  →  infrastruture
```

Controllers inject repository interfaces (`I*Repository`). Repositories delegate to DataSource classes that wrap Spring Data JPA `JpaRepository`.

### Entity Note

All 4 domain entities (`User`, `Product`, `Category`, `Role`) carry JPA annotations inside `domain/`. This is a conscious trade-off — the domain layer is not persistence-agnostic.

## Building and Running

### Prerequisites

- Docker and Docker Compose (for local stack)
- Java 25 (Corretto) — or match the toolchain in `build.gradle`
- Gradle (the wrapper `./gradlew` is included)

### Build the Fat JAR

```bash
./gradlew clean bootJar
```

The fat JAR is placed at `build/libs/`.

### Run with Docker Compose (full stack)

```bash
docker compose up --build
```

This starts both the application (port 8080) and PostgreSQL (port 5432). The Compose env vars override Spring config at runtime.

**Compose credentials:** `andrey` / `password123` (DB: `lab`)

**Note:** The `application.yml` inside the JAR uses DB `testdb` with `andrey` / `password`. The Compose file overrides these at runtime. This is intentional.

## Testing

### Prerequisites

- **Docker** — Testcontainers automatically starts a PostgreSQL 15 container for repository/integration tests. No manual DB setup is required.

### Run All Tests

```bash
./gradlew test
```

Or clean + test:

```bash
./gradlew clean test
```

The test report is available at `build/reports/tests/test/index.html`.

### How Tests Work

- Tests use `@ActiveProfiles("test")`, loading `src/test/resources/application-test.yml`.
- Repository integration tests extend `AbstractRepositoryTest`, which manages a **single shared `PostgreSQLContainer`** across all repository test classes via `@DynamicPropertySource`.
- The test profile sets `spring.jpa.hibernate.ddl-auto: create-drop` — the schema is created from entities and dropped after the test context closes.
- No Testcontainers `@Container` or `@ServiceConnection` annotations are used (unavailable in Spring Boot 4.0.1).

### Running a Specific Test Class

```bash
# Single unit test class
./gradlew test --tests "*CategoryMapperTest"

# Single repository integration test
./gradlew test --tests "*CategoryRepositoryIntegrationTest"

# All tests in a package
./gradlew test --tests "io.github.mrandrey24.clean.architecture.unit.*"
```

### Test Classes

| Test Class | Type | Tests |
|---|---|---|
| `CategoryMapperTest` | Unit | 7 |
| `ProductMapperTest` | Unit | 6 |
| `UserMapperTest` | Unit | 7 |
| `JwtServiceTest` | Unit | 5 |
| `GlobalExceptionHandlerTest` | Unit | 6 |
| `CategoryRepositoryIntegrationTest` | Repository | 5 |
| `ProductRepositoryIntegrationTest` | Repository | 5 |
| `UserRepositoryIntegrationTest` | Repository | 6 |
| `RoleRepositoryIntegrationTest` | Repository | 2 |

## Seeded Credentials

Two users are seeded on every startup via `ContextRefreshedEvent` listeners:

| Email | Password | Role |
|---|---|---|
| `andrey@gmail.com` | `andrey123` | `USER` |
| `super.admin@gmail.com` | `superadmin123` | `SUPER_ADMIN_ROLE` |

## Configuration

### application.yml (defaults)

| Property | Default Value |
|---|---|
| `spring.datasource.url` | `jdbc:postgresql://localhost:5432/testdb` |
| `spring.datasource.username` | `andrey` |
| `spring.datasource.password` | `password` |
| `security.jwt.secret-key` | 256-bit hex key |
| `security.jwt.expiration-time` | `3600000` (1 hour) |

### Environment Variable Overrides

Docker Compose and production deployments can override via `SPRING_DATASOURCE_*` and `SECURITY_JWT_*` env vars.

### Local vs Compose Config Quirk

`application.yml` uses DB `testdb`; `docker-compose.yml` uses DB `lab`. The Compose env vars override Spring config at runtime. For local development without Docker, ensure a `testdb` database exists on your PostgreSQL instance.

## API Client

An Insomnia collection is available at `Insomnia_JSON` (project root) for testing endpoints manually.
