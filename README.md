### 🎬 Movie API

A Spring Boot–based REST API for managing movies, genres, and actors.  
The project is built with clean architecture principles and uses **SQLite** as its database.  
It is designed for educational purposes as part of the **kood/Jõhvi** program, focusing on correctness, clarity, and reviewer-friendly structure.

---

## 📖 Overview

Movie API provides endpoints to create, read, update, and delete movies, genres, and actors.  
The backend is implemented with Spring Boot, Spring Data JPA, and SQLite, ensuring a lightweight setup with minimal configuration while still following professional backend conventions.

The project emphasizes:

* clear package structure  
* proper exception handling  
* correct HTTP status codes  
* separation of concerns (controller / service / repository)

---

## 🎯 Project Goals

* Build a RESTful API using Spring Boot
* Use SQLite as a lightweight relational database
* Practice CRUD operations with JPA
* Implement global exception handling
* Follow clean code and architecture principles
* Make the project easy to review and understand

---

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

* No manual SQL setup is required for reviewers.

To verify the connection, reviewers can simply run:

```

./gradlew build

```

A successful build confirms that the database configuration works correctly.

## 🔁 CRUD Operations

The API follows standard REST conventions:

| HTTP Method | Operation | Description                    |
| ----------- | --------- | ------------------------------ |
| POST        | Create    | Create a new resource          |
| GET         | Read      | Retrieve one or more resources |
| PUT         | Update    | Update an existing resource    |
| DELETE      | Delete    | Remove a resource              |

## ⚠️ Error Handling & API Behavior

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

## 🚀 Getting Started

# Prerequisites

* Java 17 or newer

* Gradle (wrapper included)

# Run build and tests

```

./gradlew clean build

```

# Run the application

```

./gradlew bootRun

```

## 🧪 Testing

The project includes a basic context load test to verify that:

* Spring Boot starts correctly

* JPA configuration is valid

* SQLite connection works

Additional tests can be added later as the project grows.

## 🎓 Educational Context

This project is developed as part of the kood/Jõhvi coding program, which emphasizes:

* peer-to-peer learning

* project-based development

* real-world backend practices

Learn more at: https://kood.tech

## 👥 Contributors

* Heilika – Project setup, database configuration, exception handling

* Tanel – Entities, repositories, services, controllers

## 📄 License

This is an educational project created for learning purposes.


Built with ❤️ as part of the kood/Jõhvi program
