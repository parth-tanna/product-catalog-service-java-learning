# Product Catalog Service

A Java + Spring Boot microservice for managing a product catalog, built as a hands-on learning project while transitioning from Node.js/TypeScript to the Java ecosystem.

## Tech Stack

- Java 21
- Spring Boot 3.4
- Spring Data JPA + Hibernate
- Flyway (schema migrations)
- H2 (in-memory, dev / test)
- JUnit 5 + Mockito + MockMvc
- Docker (multi-stage build)
- Spring Boot Actuator

## Project Structure

```
src/main/java/com/example
├── ProductApplication.java        # @SpringBootApplication entry point
├── controller                     # REST endpoints
├── service                        # Business logic + @Transactional
├── repository                     # Spring Data JPA repositories
├── model                          # JPA entities (Product, Review)
├── dto                            # Request / response DTOs
└── exception                      # GlobalExceptionHandler, custom exceptions

src/main/resources
├── application.properties
└── db/migration                   # Flyway versioned migrations (V1, V2, V3)

src/test/java/com/example
├── service/ProductServiceTest     # Unit tests (JUnit + Mockito)
└── ProductIntegrationTest         # Integration tests (@SpringBootTest + MockMvc)
```

## Running

### Locally

```bash
./mvnw spring-boot:run        # or: mvn spring-boot:run
```

App listens on `http://localhost:8080`.

### Endpoints

| Method | Path                          | Description                                  |
|--------|-------------------------------|----------------------------------------------|
| GET    | /products                     | Paginated list (supports `page`, `size`, `sort`) |
| GET    | /products/{id}                | Single product or 404                        |
| POST   | /products                     | Create product (validated)                   |
| POST   | /products/with-reviews        | Create product + reviews in one transaction  |
| GET    | /actuator/health              | Liveness/readiness check                     |
| GET    | /actuator/info                | Build info                                   |
| GET    | /h2-console                   | H2 web console (dev only)                    |

### Tests

```bash
mvn test
```

13 tests: 6 unit (ProductServiceTest), 7 integration (ProductIntegrationTest).

### Docker

```bash
mvn -DskipTests package
docker build -t product-service .
docker run --rm -p 8080:8080 product-service
```

Then:

```bash
curl http://localhost:8080/products
curl http://localhost:8080/actuator/health
```
