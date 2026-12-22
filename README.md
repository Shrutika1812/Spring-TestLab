# Spring Boot Testing: JUnit 5 & Mockito

A practical Spring Boot REST API project focused on automated testing. The sample application manages products and demonstrates unit, MVC-slice, and integration tests.

## Tech stack
- Java 17
- Spring Boot 3.4.4
- Maven
- JUnit 5 and Mockito
- MockMvc
- Spring Data JPA and H2 in-memory database

## What this repository demonstrates
1. JUnit 5 assertions and test lifecycle
2. Mockito stubbing, verification, and dependency mocking
3. Service-layer unit tests
4. Controller tests with `@WebMvcTest` and MockMvc
5. Request validation and exception-response tests
6. Full application integration testing with `@SpringBootTest`
7. H2 database isolation for repeatable tests

## Run the application
Requires JDK 17 and Maven.

```bash
mvn spring-boot:run
```

The API starts at `http://localhost:8080`.

## Run all tests

```bash
mvn clean test
```

## Sample API requests

Create a product:

```http
POST /api/products
Content-Type: application/json

{"name":"Keyboard","price":1200}
```

Get all products: `GET /api/products`

Get one product: `GET /api/products/1`

Update a product: `PUT /api/products/1`

Delete a product: `DELETE /api/products/1`

Paginated products: `GET /api/products/page?page=0&size=5&sort=name,asc`

## Project structure

```text
src/main/java/com/shrutika/testing
├── controller
├── dto
├── entity
├── exception
├── repository
└── service

src/test/java/com/shrutika/testing
├── controller       # MVC/controller tests
├── service          # JUnit + Mockito unit tests
└── integration      # Full Spring context + H2 tests
```

## Notes
- The application uses an in-memory H2 database, so no separate database installation is needed.
- Tests are designed to run independently and clear integration-test data before each test.
