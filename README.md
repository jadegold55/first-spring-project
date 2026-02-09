# First Spring Project

This is an educational project I built to learn the basics of Spring Boot and backend development in Java.

## What I Learned

- Setting up a Spring Boot REST API
- Organizing code into layers (Controller, Service, Repository, Entity)
- Using JPA/Hibernate for database access
- Creating DTOs and Mappers to separate API concerns from database concerns
- Request validation with Jakarta Bean Validation annotations
- Global exception handling with `@ControllerAdvice`
- Working with Docker Compose to connect a frontend to my backend

## About the Project

This is a **Task Management App** with a REST API that supports creating, reading, updating, and deleting tasks. Each task has a title, description, due date, priority, and status.

The **frontend UI** was pre-built as a Docker image by [Devtiro](https://github.com/devtiro) as part of a YouTube tutorial. I only worked on the **backend** — the Spring Boot API that the frontend communicates with.

## Running the App

1. Start the backend:
   ```
   ./mvnw spring-boot:run
   ```

2. Start the frontend (requires Docker):
   ```
   docker compose up
   ```

3. Open the app at [http://localhost:3000](http://localhost:3000)
