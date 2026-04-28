# Farming Backend (Spring + MySQL)

Fresh backend implemented with Spring Boot and MySQL.

## Requirements

- Java 17+
- Maven
- MySQL 8+

## Run

1. Create database (optional, app can auto-create):
   ```sql
   CREATE DATABASE agrova_farming_db;
   ```
2. Set DB values in `src/main/resources/application.properties` (or env vars).
3. Start backend from `backend`:
   ```bash
   mvn spring-boot:run
   ```

Backend base URL: `http://localhost:8080/api`

## API Routes Used By Frontend

- `POST /api/auth/signup`
- `POST /api/auth/login`
- `GET /api/auth/verify/{token}`
- `GET /api/farmer-posts`
- `GET /api/farmer-posts/user/{userId}`
- `POST /api/farmer-posts`
- `DELETE /api/farmer-posts/{postId}`
- `GET /api/expert-posts`
- `GET /api/expert-posts/user/{userId}`
- `POST /api/expert-posts`
- `DELETE /api/expert-posts/{postId}`
