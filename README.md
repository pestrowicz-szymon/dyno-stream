# DynoStream

Vehicle telemetry platform: OBD2 data recorded by a mobile dyno app is streamed through Apache Kafka to Spring Boot services that calculate engine power and torque, store every run and show the results live in a web dashboard.

> **Status:** early development. App was build with Spring Initializr, but nothing has been implemented yet.

## Why this project

DynoStream is the backend for [MobileCarDyno](https://github.com/pestrowicz-szymon/MobileCarDyno), an Android app built as my engineering thesis. The app reads live engine data from a car through a Bluetooth ELM327 adapter and calculates horsepower and torque on the phone. DynoStream moves that work to a server, so that runs are stored per user and vehicle, can be compared over time and can be watched live in the browser.

## Architecture

```mermaid
flowchart LR
    phone["Mobile dyno app<br/>(Kotlin)"] -->|REST| ingest[ingest-service]
    sim[Simulator] -->|REST| ingest
    ingest -->|telemetry.samples| kafka[(Apache Kafka)]
    kafka --> processing[processing-service]
    processing --> pg[(PostgreSQL)]
    processing --> redis[(Redis)]
    processing -->|REST + WebSocket| web["Web dashboard<br/>(React)"]
```

- **ingest-service** accepts batches of samples from the phone or the simulator, validates them and publishes them to Kafka.
- **processing-service** consumes the samples, stores them, calculates power and torque when a run is finished and exposes the main REST API and a WebSocket for live data.
- **Simulator** generates realistic test runs, so the whole system can be run and demonstrated without a car.

The project starts as a single Spring Boot application and is split into services once the core features work.

## Tech stack

| Area | Technology |
| --- | --- |
| Language | Java 25 |
| Framework | Spring Boot 4 (Web, Validation, Data JPA, Security, WebSocket) |
| Database | PostgreSQL, Flyway migrations, Hibernate |
| Messaging | Apache Kafka, Spring for Apache Kafka |
| Cache | Redis |
| Security | Spring Security, JWT, BCrypt |
| API documentation | springdoc-openapi (Swagger UI) |
| Testing | JUnit 5, Mockito, AssertJ, Testcontainers |
| Frontend | React, TypeScript, Vite |
| Infrastructure | Docker, Docker Compose, GitHub Actions, GitHub Container Registry |
| Observability | Spring Boot Actuator, Micrometer, Prometheus, Grafana |

## Planned features

- [ ] Vehicles and dyno runs per user
- [ ] Batch upload of samples with duplicate protection
- [ ] Power and torque calculation with a power curve per run
- [ ] Comparison of two runs, for example before and after a modification
- [ ] JWT authentication, each user sees only their own data
- [ ] Telemetry pipeline through Kafka with alerts
- [ ] Live view of a run in the browser
- [ ] Integration with the MobileCarDyno Android app
- [ ] Metrics dashboards and public deployment
