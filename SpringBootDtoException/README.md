# SpringBootDtoException

An independent Spring Boot REST CRUD example for student records. It demonstrates request/response DTOs, DTO-to-entity mapping in a service, Spring Data JPA, and MySQL. The project is separate from the similarly named `SpringBootJPACurd/` example.

## Runtime flow

```text
HTTP client
  -> Spring MVC / StudentController
  -> StudentService (DTO/entity mapping and CRUD rules)
  -> StudentRepository (Spring Data JPA)
  -> Student entity / Hibernate
  -> MySQL Connector/J
  -> MySQL: student_curd_db
```

## Where to find things

| Path | Responsibility |
| --- | --- |
| `src/main/java/in/strike/SpringBootCurdDemo/SpringBootCurdDemoApplication.java` | Spring Boot application entry point |
| `src/main/java/in/strike/SpringBootCurdDemo/controller/StudentController.java` | REST routes and HTTP status handling |
| `src/main/java/in/strike/SpringBootCurdDemo/dto/` | Request and response DTOs |
| `src/main/java/in/strike/SpringBootCurdDemo/service/StudentService.java` | CRUD behavior and DTO/entity conversions |
| `src/main/java/in/strike/SpringBootCurdDemo/repository/StudentRepository.java` | JPA repository and active-student queries |
| `src/main/java/in/strike/SpringBootCurdDemo/entity/Student.java` | Persisted student fields |
| `src/main/resources/application.properties` | Application and datasource defaults |
| `pom.xml` | Java, Spring Boot, JPA, WebMVC, and MySQL dependencies |

## Endpoints

Base path: `/app/students`

| Method | Path | Purpose |
| --- | --- | --- |
| `POST` | `/create` | Create from `StudentCreateRequestDto`; returns `201 Created` |
| `GET` | `/getAll` | List non-deleted students; returns `404` when the list is empty |
| `GET` | `/get/{id}` | Get a non-deleted student by ID |
| `PUT` | `/update/{id}` | Update an existing non-deleted student |
| `DELETE` | `/delete/{id}` | Permanently delete a student |
| `PATCH` | `/soft-delete?id={id}` | Mark a student deleted without removing its row |

The controller currently accepts the `Student` entity directly for `PUT /update/{id}`. The dedicated `StudentUpdateRequestDto` exists, but is not currently used by that route.

Despite the directory name, there is currently no custom exception type or global `@ControllerAdvice` handler. Not-found responses are handled in the controller for several routes; the missing-ID `GET` path should be reviewed because the service attempts to map the absent entity before the controller can return its intended `404`.

## Run locally

Requirements: JDK 21 and a local MySQL server. Create the database once:

```sql
CREATE DATABASE student_curd_db;
```

Override the datasource settings with your local credentials, then start the app:

```sh
export SPRING_DATASOURCE_URL='jdbc:mysql://localhost:3306/student_curd_db?allowPublicKeyRetrieval=true&useSSL=false'
export SPRING_DATASOURCE_USERNAME='root'
export SPRING_DATASOURCE_PASSWORD='your-local-password'

./mvnw spring-boot:run
```

Run the current tests with:

```sh
./mvnw test
```

The existing test is a Spring application-context load test. Hibernate schema updates and SQL logging are enabled in the current properties; use suitable migration and logging settings before deploying beyond local development. Do not commit real database credentials.

For the repository-wide project list and architecture overview, see the [root README](../README.md).
