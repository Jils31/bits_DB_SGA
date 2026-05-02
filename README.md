# Library Management System

A Spring Boot MVC application managing **Books** and **Authors** with a One-to-Many relationship, implementing Create, Read, and Update operations using JPA, JSP, and JSTL.

## Technology Stack
- Java 17
- Spring Boot 3.2
- Spring Data JPA
- JSP + JSTL (Jakarta)
- H2 In-Memory Database (MySQL config also provided)
- JUnit 5 + Mockito
- Maven

## Entity Relationship
- **Author (1) ←→ (Many) Book**
- One author can have many books, each book belongs to exactly one author.

## How to Run
```bash
mvn clean install
mvn spring-boot:run
```
Then open: http://localhost:8080

H2 Console: http://localhost:8080/h2-console (JDBC URL: `jdbc:h2:mem:librarydb`)

## Endpoints
| URL | Description |
|-----|-------------|
| `/` | Home page |
| `/books` | List all books with author (INNER JOIN) |
| `/books/new` | Add new book form |
| `/books/edit/{id}` | Edit existing book |
| `/authors` | List all authors |
| `/authors/new` | Add new author form |
| `/authors/edit/{id}` | Edit existing author |

## Run Tests
```bash
mvn test
```
