# QShop

Backend for a simulated single-seller B2C electrical-goods store (retail-first).

## Prerequisites

- JDK 25 (Temurin recommended)
- Docker (Docker Desktop or compatible engine)
- Git

## Setup

Clone the repository, then create a local environment file:

```bash
cp .env.example .env
```

Edit `.env` if needed. `POSTGRES_PASSWORD` is required. Do not commit `.env`.

## Run

Start the application (PostgreSQL is started automatically via Docker Compose):

```bash
./gradlew bootRun
```

On Windows:

```bat
.\gradlew.bat bootRun
```

The API listens on `http://localhost:8080`.

## Test

```bash
./gradlew clean check
```

On Windows:

```bat
.\gradlew.bat clean check
```

Integration tests use PostgreSQL through Testcontainers. Docker must be running.

## Build

```bash
./gradlew clean build
```

Requires Docker, because the build runs the test suite (Testcontainers). To build the JAR without tests:

```bash
./gradlew clean assemble
```

## Project layout

```text
src/main/java          Application sources
src/main/resources     Configuration and Flyway migrations
src/test/java          Tests (Testcontainers, Modulith, smoke)
compose.yaml           Local PostgreSQL for development
gradle/libs.versions.toml  Version catalog
```

## Documentation

Working product and engineering documentation is maintained in the project Confluence space. Public documentation for reviewers will live under `docs/` as the project grows.

## License

No license file is published yet.
