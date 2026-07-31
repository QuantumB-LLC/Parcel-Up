# ParcelGH Backend

Spring Boot backend for ParcelGH, a nationwide lorry-station parcel delivery platform for
Ghana. This is an early-stage skeleton: project structure, database/config wiring, and
module boundaries are in place, but the auth, parcel, tracking, notification, and payment
modules themselves are not yet implemented.

## Tech Stack

- Java 17
- Spring Boot 3.3 (Web, Data JPA, Security, Validation, Actuator)
- PostgreSQL + Flyway (schema migrations)
- springdoc-openapi (Swagger UI)
- Lombok
- Maven
- JUnit 5 / Mockito

## Project Structure

```
src/main/java/com/parcelgh/backend/
  config/          Cross-cutting config (OpenAPI, Security)
  exception/        Global exception handling
  auth/            Authentication & authorization (not yet implemented)
  users/           User accounts (not yet implemented)
  stations/        Station management (not yet implemented)
  parcels/         Parcel registration (not yet implemented)
  tracking/        Parcel tracking & scan events (not yet implemented)
  notifications/   SMS/WhatsApp/push notifications (not yet implemented)
  payments/        Mobile Money / card payments (not yet implemented)
  admin/           Platform administration (not yet implemented)
src/main/resources/
  application.yml       Default config (reads DB_URL/DB_USERNAME/DB_PASSWORD)
  application-test.yml  H2 in-memory profile used by tests
  db/migration/          Flyway migrations
```

`SecurityConfig` currently permits all requests — it's a placeholder until the auth module
implements real JWT-based authentication and role-based access control.

## Prerequisites

- JDK 17
- Maven (a wrapper is included, but see note below on Windows/Git Bash)
- Docker Desktop (for running against a real PostgreSQL instance)

## Running Locally

Build and run the test suite (uses an in-memory H2 database, no external services needed):

```bash
mvn test
```

Package the application:

```bash
mvn -DskipTests package
```

> **Note:** `./mvnw` can fail to bootstrap on Windows/Git Bash environments (a cross-filesystem
> move error). If that happens, use a locally installed `mvn` instead — the wrapper works fine
> in CI/Linux/macOS environments.

## Running with Docker

This spins up PostgreSQL and the backend together:

```bash
docker compose up --build
```

- Backend: http://localhost:8080
- Swagger UI: http://localhost:8080/swagger-ui/index.html
- Health check: http://localhost:8080/actuator/health

If port 8080 is already in use on your machine (`Error response from daemon: ports are not
available ... bind: Only one usage of each socket address is normally permitted`), override the
host port with `BACKEND_PORT`:

```bash
# bash / Git Bash
BACKEND_PORT=8090 docker compose up --build
```

```powershell
# PowerShell
$env:BACKEND_PORT="8090"; docker compose up --build
```

**To stop it:**

- If it's running attached in your terminal (no `-d` flag), press **Ctrl+C**.
- If you started it detached or want to stop it from another terminal:
  ```bash
  docker compose stop
  ```
  This keeps the containers and the Postgres data volume around — `docker compose up -d`
  brings them right back. Use `docker compose down` instead if you also want the containers
  removed (add `-v` to also delete the data volume).

## Database Migrations

Schema changes are managed by Flyway, not Hibernate auto-DDL. Add new versioned SQL files
under `src/main/resources/db/migration/` (e.g. `V2__create_users_table.sql`) — never edit an
already-applied migration.
