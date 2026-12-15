# SpringBootDtoException

A Spring Boot REST API for creating, reading, updating, and deleting student records. It demonstrates request/response DTOs, service-layer mapping between DTOs and JPA entities, request validation, and centralized exception handling.

## Features

- CRUD endpoints for student records.
- Separate request and response DTOs; the entity is not returned directly by the API.
- Bean Validation for request data.
- Soft-delete support; normal list and lookup operations omit soft-deleted students.
- A `@RestControllerAdvice` maps not-found, duplicate-email, and validation exceptions to JSON responses.
- Spring Data JPA with MySQL.

## Application flow

```text
HTTP client
  -> StudentController
  -> StudentService (business rules and DTO/entity mapping)
  -> StudentRepository
  -> Student entity / Hibernate
  -> MySQL
```

## Project layout

| Path | Responsibility |
| --- | --- |
| `src/main/java/in/strike/SpringBootCurdDemo/SpringBootCurdDemoApplication.java` | Spring Boot entry point |
| `src/main/java/in/strike/SpringBootCurdDemo/controller/StudentController.java` | REST routes and HTTP responses |
| `src/main/java/in/strike/SpringBootCurdDemo/dto/` | Request, response, and error DTOs |
| `src/main/java/in/strike/SpringBootCurdDemo/service/StudentService.java` | CRUD logic and DTO/entity mapping |
| `src/main/java/in/strike/SpringBootCurdDemo/repository/StudentRepository.java` | Spring Data JPA queries |
| `src/main/java/in/strike/SpringBootCurdDemo/entity/Student.java` | Persisted student model |
| `src/main/java/in/strike/SpringBootCurdDemo/exception/` | Custom exceptions and global exception handler |
| `src/main/resources/application.properties` | Application and datasource configuration |
| `pom.xml` | Java, Spring Boot, and dependency configuration |

## API

Base URL: `http://localhost:8080/app/students`

| Method | Path | Description | Success |
| --- | --- | --- | --- |
| `POST` | `/app/students` | Create a student | `201 Created` |
| `GET` | `/app/students` | List students that are not soft-deleted | `200 OK` |
| `GET` | `/app/students/{id}` | Get a student by ID, unless soft-deleted | `200 OK` |
| `PUT` | `/app/students/{id}` | Update a student by ID | `200 OK` |
| `DELETE` | `/app/students/{id}` | Permanently delete a student | `204 No Content` |
| `PATCH` | `/app/students/soft-delete?id={id}` | Mark a student as deleted | `204 No Content` |

An empty list request returns `200 OK` with `[]`. The API does not include the database ID in its student response DTOs.

### Create a student

```sh
curl -X POST http://localhost:8080/app/students \
  -H 'Content-Type: application/json' \
  -d '{
    "name": "Asha Kumar",
    "email": "asha@example.com",
    "age": 20,
    "rollNo": 101,
    "subject": "Computer Science"
  }'
```

`name` must contain 2–50 characters, `email` must be a valid email address, `age` must be at least 18, and `rollNo` must be positive. The update request takes `name`, `age`, `rollNo`, and `subject`; `email` is not changed by the update endpoint.

**Known validation issue:** The update DTO currently applies `@NotBlank` to the numeric `rollNo` field. `@NotBlank` is intended for strings and may cause validation to fail; use `@NotNull` with `@Positive` for this field.

### Error responses

The global exception handler returns `404 Not Found` for missing students, `409 Conflict` for duplicate email addresses, and `400 Bad Request` for request validation errors. Validation errors include a `fieldErrors` object. Error bodies also include a timestamp, status, message, error name, and request path.

## Run locally

Requirements: JDK 21, Maven (or use the included wrapper), and a running MySQL server.

Create the database:

```sql
CREATE DATABASE student_curd_db;
```

Configure the connection using environment variables rather than committing credentials:

```sh
export SPRING_DATASOURCE_URL='jdbc:mysql://localhost:3306/student_curd_db?allowPublicKeyRetrieval=true&useSSL=false'
export SPRING_DATASOURCE_USERNAME='root'
export SPRING_DATASOURCE_PASSWORD='your-local-password'
```

Run the application:

```sh
./mvnw spring-boot:run
```

Run tests:

```sh
./mvnw test
```

The current test loads the Spring application context, so MySQL must be available and configured when running it.

## Configuration notes

The current `application.properties` uses `spring.jpa.hibernate.ddl-auto=update`, which lets Hibernate create or adjust schema objects based on the entities without dropping existing tables. This is convenient during development; use a migration tool such as Flyway or Liquibase and a production-appropriate setting such as `validate` for deployed environments. SQL output and detailed error messages are also enabled in the current configuration; review these before production use.

For the repository-wide project list and architecture overview, see the [root README](../README.md).
