# Rent Management Spring Boot Backend

## Overview
This backend provides REST APIs for owner authentication, property management, tenant management, rent payments, and dashboard summaries.

## Run
Requires Maven installed on the machine.

```bash
cd spring-backend
mvn spring-boot:run
```

If you do not have Maven installed, install it or add a Maven wrapper separately.

## Configuration
The project uses `src/main/resources/application.properties` with PostgreSQL settings by default.

- `DB_HOST` default: `localhost`
- `DB_PORT` default: `5432`
- `DB_NAME` default: `rentdb`
- `DB_USERNAME` default: `postgres`
- `DB_PASSWORD` default: `postgres`

To use PostgreSQL, start a local PostgreSQL server and set environment variables if needed.

If you want a lightweight H2 fallback for local testing, run with the `h2` profile:

```bash
cd spring-backend
mvn spring-boot:run -Dspring-boot.run.profiles=h2
```

## Viewing database entries

### PostgreSQL
1. Start PostgreSQL and ensure the database exists:
   ```bash
   createdb -h localhost -p 5432 -U postgres rentdb
   ```
2. Run the backend:
   ```bash
   DB_HOST=localhost DB_PORT=5432 DB_NAME=rentdb DB_USERNAME=postgres DB_PASSWORD=postgres mvn spring-boot:run
   ```
3. Query the tables using `psql`:
   ```bash
   psql -h localhost -p 5432 -U postgres -d rentdb
   SELECT * FROM owners;
   SELECT * FROM properties;
   SELECT * FROM tenants;
   SELECT * FROM payments;
   ```

### REST API inspection
Use the API endpoints to view entries after login/register. For example:
- `GET /api/properties`
- `GET /api/tenants`
- `GET /api/payments`

### H2 console
When running with `-Dspring-boot.run.profiles=h2`, open:
- `http://localhost:8080/h2-console`

Use JDBC URL `jdbc:h2:mem:rentdb`, user `sa`, password empty.

## Available API endpoints

### Authentication
- `POST /api/auth/login`
- `POST /api/auth/register`
- `GET /api/auth/me`

### Dashboard
- `GET /api/dashboard/summary`
- `GET /api/dashboard/rent-trends`
- `GET /api/dashboard/notifications`

### Properties
- `GET /api/properties`
- `GET /api/properties/{id}`
- `POST /api/properties`
- `PUT /api/properties/{id}`
- `DELETE /api/properties/{id}`

### Tenants
- `GET /api/tenants`
- `GET /api/tenants/{id}`
- `POST /api/tenants`
- `PUT /api/tenants/{id}`
- `DELETE /api/tenants/{id}`

### Payments
- `GET /api/payments`
- `GET /api/payments/{id}`
- `POST /api/payments`
- `PUT /api/payments/{id}`
- `DELETE /api/payments/{id}`

## Notes
- JWT authentication is supported with bearer tokens.
- Owner-related data is filtered by owner ID from the authenticated token.
- The current setup uses in-memory H2 database for development.
