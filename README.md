# JPA Locking Demo

This project demonstrates two database locking strategies (Pessimistic and Optimistic) using Spring Boot and JPA, and compares their behavior under concurrent load. 

## Setup Instructions

1. Ensure you have Docker and Docker Compose installed.
2. The project uses a `.env.example` file for its environment configuration. This configuration is automatically loaded by the `docker-compose.yml` file, so no manual `.env` file creation is required for the default setup.
3. Start the application and database using Docker Compose:

```bash
docker-compose up --build
```

This command will:
- Start a PostgreSQL database and run the `db/init.sql` seed script.
- Build and start the Spring Boot application on port 8080.

The application includes a healthcheck to ensure it waits for the database to be fully initialized.

## Endpoints

- **Reset System**: `POST /api/products/reset`
- **Get Product**: `GET /api/products/{id}`
- **Pessimistic Order**: `POST /api/orders/pessimistic`
- **Optimistic Order**: `POST /api/orders/optimistic`
- **Get Stats**: `GET /api/orders/stats`

## Concurrency Testing

A bash script `concurrent-test.sh` is provided to simulate concurrent requests.

Make the script executable:
```bash
chmod +x concurrent-test.sh
```

### Test Pessimistic Locking
```bash
# Reset state first
curl -X POST http://localhost:8080/api/products/reset

# Send 30 requests (each asking for 1 item). Initial stock is 20.
./concurrent-test.sh http://localhost:8080/api/orders/pessimistic 1 1 30
```
Expectation: 20 requests succeed, 10 fail with "Not enough stock available". No stock drops below 0.

### Test Optimistic Locking
```bash
# Reset state first
curl -X POST http://localhost:8080/api/products/reset

# Send 30 requests concurrently
./concurrent-test.sh http://localhost:8080/api/orders/optimistic 1 1 30
```
Expectation: Many requests will fail with a `409 Conflict` (Conflict detected) due to `OptimisticLockException` because multiple transactions attempt to update the same version simultaneously.

## Design Decisions

- **Transaction Isolation Level**: The default `READ_COMMITTED` was used. The pessimistic lock (`PESSIMISTIC_WRITE`) handles conflicts properly at the database level by acquiring a row-level lock (e.g. `SELECT ... FOR UPDATE`), meaning we don't need a higher isolation level like `SERIALIZABLE`.
- **Statistics**: Stats are tracked in-memory using `AtomicLong` within a singleton service to keep the logic lightweight. Wait times are currently not measured accurately and return `-1` as requested.
