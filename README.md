****# Spring Boot Basics

This repository is a collection of small, independent Java/Spring learning projects. It is not a single deployable application or a Maven multi-module build: each directory has its own `pom.xml` and should be built or run separately.

## Projects

| Directory | What it demonstrates | Main entry point |
| --- | --- | --- |
| `SpringCore/` | Spring beans, dependency injection, qualifiers, and bean lifecycle callbacks | `com.example.Main` |
| `SpringBootResourceProperties/` | Spring Boot startup, `ApplicationRunner`/`CommandLineRunner`, and binding `application.properties` to `PaymentProperties` | `SpringBootCoreDemo2Application` |
| `SpringMVCCurd/` | Spring MVC with an embedded Tomcat server and an in-memory student repository | `com.example.Main` |
| `ServletCurd/` | Jakarta Servlet user CRUD using an in-memory map; packaged as a WAR | `com.example.servlet.UserServlet` |
| `SpringBootJPACurd/` | Spring Boot REST CRUD, Spring Data JPA, MySQL, and soft deletion | `SpringBootCurdDemoApplication` |
| `SpringBootDtoException/` | DTO-oriented Spring Boot REST CRUD, DTO/entity mapping, JPA, and MySQL | `SpringBootCurdDemoApplication` |

Each project is a teaching example and has its own dependency versions and behavior. In-memory examples lose data when their process stops. The JPA projects require a reachable MySQL database.

## Requirements

- JDK 21
- MySQL for `SpringBootJPACurd` and `SpringBootDtoException`
- Maven for projects without a Maven wrapper; the Spring Boot projects include `mvnw`

## Run a Spring Boot project

Run commands from the selected project directory. For example:

```sh
cd SpringBootResourceProperties
./mvnw spring-boot:run
```

Other Spring Boot projects can be run the same way:

```sh
(cd SpringBootJPACurd && ./mvnw spring-boot:run)

# or
(cd SpringBootDtoException && ./mvnw spring-boot:run)
```

Run a project's tests from its directory with `./mvnw test`. `SpringCore`, `SpringMVCCurd`, and `ServletCurd` do not currently include Maven wrappers; import their `pom.xml` into an IDE or use an installed Maven. `SpringCore` and `SpringMVCCurd` have `Main` classes intended to be run as Java applications. `ServletCurd` builds a WAR for deployment to a compatible Jakarta Servlet container.

## MySQL setup for the JPA examples

Create the development database before starting either JPA application:

```sql
CREATE DATABASE student_curd_db;
```

Supply connection settings through Spring Boot environment-variable overrides rather than committing local credentials:

```sh
export SPRING_DATASOURCE_URL='jdbc:mysql://localhost:3306/student_curd_db?allowPublicKeyRetrieval=true&useSSL=false'
export SPRING_DATASOURCE_USERNAME='root'
export SPRING_DATASOURCE_PASSWORD='your-local-password'

(cd SpringBootDtoException && ./mvnw spring-boot:run)
```

Use the same settings to run `SpringBootJPACurd`. Both projects currently configure Hibernate schema updates (`ddl-auto=update`) and SQL logging; treat these as local-development settings, not production defaults. Keep actual credentials out of source control.

## `SpringBootDtoException` request flow

The diagram below describes the runtime path of that project. Its routes, DTOs, service logic, repository, entity, and database configuration live under `SpringBootDtoException/`.

```mermaid
flowchart LR
    Client[HTTP client] -->|JSON request| Controller[StudentController]
    Controller -->|request and response types| DTOs[DTO contracts]
    Controller -->|CRUD call| Service[StudentService]
    Service -->|save and find operations| Repository[StudentRepository]
    Repository --> Entity[Student JPA entity]
    Entity -->|JDBC via MySQL Connector/J| DB[(MySQL student_curd_db)]
    Service -->|mapped result| Controller
    Controller -->|HTTP status and body| Client
```

The exact routes and project-specific setup are documented in [`SpringBootDtoException/README.md`](SpringBootDtoException/README.md).

## Local tooling and generated files

Agent skills and generated diagrams are developer tooling, not application dependencies. Keep locally installed tools and generated output out of commits unless the team explicitly decides to maintain or publish them. The repository's `.gitignore` covers normal build output; local-only tool exclusions can be kept in `.git/info/exclude`.
