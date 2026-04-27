# Product Catalog Service

A Java/Spring Boot microservice for managing a product catalog, built as a hands-on learning project while transitioning from Node.js/TypeScript to the Java ecosystem.

## Goals

- Learn Java fundamentals and compare with TypeScript
- Build a production-ready REST API with Spring Boot
- Work with relational databases via JPA/Hibernate + Flyway
- Write unit and integration tests
- Containerize with Docker and prepare for cloud deployment

## Tech Stack

- Java 21
- Maven
- Spring Boot 3.x (added Day 3)
- JPA + Hibernate + Flyway (added Day 5-6)
- H2 (dev) / Postgres-ready
- JUnit 5 + Mockito (added Day 8-9)
- Docker (added Day 10)

## Running (Day 1)

```bash
mvn compile
java -cp target/classes com.example.Main
```

Expected output:

```
Product Name: Laptop
```
