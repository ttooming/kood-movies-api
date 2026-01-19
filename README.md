### 🎬 Movie API

A Spring Boot–based REST API for managing movies, genres, and actors.  
The project is built with clean architecture principles and uses **SQLite** as its database.  
It is designed for educational purposes as part of the **kood/Jõhvi** program, focusing on correctness, clarity, and reviewer-friendly structure.


## 📖 Overview

Movie API provides endpoints to create, read, update, and delete movies, genres, and actors.  
The backend is implemented with Spring Boot, Spring Data JPA, and SQLite, ensuring a lightweight setup with minimal configuration while still following professional backend conventions.

The project emphasizes:

* clear package structure  
* proper exception handling  
* correct HTTP status codes  
* separation of concerns (controller / service / repository)


## 🎯 Project Goals

* Build a RESTful API using Spring Boot
* Use SQLite as a lightweight relational database
* Practice CRUD operations with JPA
* Implement global exception handling
* Follow clean code and architecture principles
* Make the project easy to review and understand


## 🧱 Project Structure

```

src/main/java/kood/mdb/
├─ MdbApplication.java          # Application entry point
│
├─ controller/                  # REST controllers (HTTP layer)
│
├─ service/                     # Business logic
│
├─ repository/                  # JPA repositories
│
├─ entity/                      # JPA entities (Movie, Genre, Actor)
│
├─ exception/                   # Global exception handling
│   ├─ GlobalExceptionHandler.java
│   └─ ResourceNotFoundException.java
│
├─ dto/                         # Data Transfer Objects (optional / later)
│
src/main/resources/
├─ application.properties       # Database & JPA configuration
│
src/test/java/kood/mdb/
└─ MdbApplicationTests.java     # Context load test

```

## 🗄️ Database Configuration (SQLite)

This project uses SQLite as its database.

# 📍 Where reviewers can find the configuration

All database configuration is located in the standard Spring Boot configuration file:

```
src/main/resources/application.properties

```

# 🔧 Key properties
Typical configuration includes:

```
spring.datasource.url=jdbc:sqlite:movie.db
spring.datasource.driver-class-name=org.sqlite.JDBC
spring.jpa.database-platform=org.hibernate.community.dialect.SQLiteDialect

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true

```

## ℹ️ Important notes

* The SQLite database file (movie.db) is created automatically when the application starts.

* The database file itself is ignored in Git via .gitignore.

* Reviewers **do not need to create or import any database manually**.

* Hibernate automatically creates and updates the database schema based on the entity classes.
No manual SQL setup is required.


## 🚀 Build & Run Instructions

The project uses the **Gradle Wrapper**, so no local Gradle installation is required.
Build the project:

```
./gradlew build
```

Run the application:

```
./gradlew bootRun

```

These commands are **shell-agnostic** and work in:
- bash / zsh (Linux, macOS)
- cmd / PowerShell (Windows)

A successful build confirms that:
- Spring Boot starts correctly
- JPA configuration is valid
- SQLite connection works


## 🔁 CRUD Operations & REST Conventions

The API follows standard REST conventions:

| HTTP Method | Operation | Description                    |
| ----------- | --------- | ------------------------------ |
| POST        | Create    | Create a new resource          |
| GET         | Read      | Retrieve one or more resources |
| PUT         | Update    | Update an existing resource    |
| DELETE      | Delete    | Remove a resource              |

POST endpoints return 201 Created.
GET endpoints return **200 OK**  
PATCH endpoints return **200 OK**  
DELETE endpoints return **204 No Content**


## 🔄 PATCH & Relationship Handling
Movies, genres, and actors are connected using **many-to-many relationships**.

PATCH requests support:
- updating basic movie fields (title, releaseYear, duration)
- updating genres and actors via **query parameters**

Example:/api/movies/{id}?genreIds=4,5&actorIds=20,21,22

Request body may contain only the fields that need updating.

The update logic:
* clears old relationships when new IDs are provided
* safely re-attaches updated relationships
* does not allow modifying entity IDs

## 🧪 Testing

Manual testing

The API is designed to be tested using **Postman**.

A Postman collection named **Movie Database API** is included in the repository and contains:
- CRUD requests for Movie, Genre, and Actor
- PATCH examples
- filtering and relationship queries

### Testing documentation

All detailed testing instructions and example requests are documented in info.md.

This includes:
* full CRUD request examples
* PATCH request patterns
* expected HTTP status codes
* example error responses

## ⚠️ Error Handling

The project uses a global exception handler to ensure consistent and clear API responses.

# Implemented rules

* Resource not found → 404 NOT FOUND

* Invalid request data → 400 BAD REQUEST

* Conflict situations (later) → 409 CONFLICT


## Example
If a movie with a given ID does not exist:

```

{
  "timestamp": "2026-01-15T10:40:53",
  "status": 404,
  "error": "Not Found",
  "message": "Movie with id 5 not found"
}

```

## 🎓 Educational Context

This project is developed as part of the kood/Jõhvi coding program, which emphasizes:

* peer-to-peer learning

* project-based development

* real-world backend practices

Learn more at: https://kood.tech

## 👥 Contributors

* Heilika – Project setup, database configuration, exception handling

* Tanel – Entities, repositories, services, controllers, API logic

## 📄 License

This is an educational project created for learning purposes.


Built with ❤️ as part of the kood/Jõhvi program
