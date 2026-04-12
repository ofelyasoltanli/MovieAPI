# Movie API

A REST API for managing a movie database. Built with Spring Boot and secured with JWT authentication.

## Stack

- Java 17
- Spring Boot
- Spring Security + JWT
- PostgreSQL
- Hibernate / JPA
- Swagger (OpenAPI 3)
- Gradle

## Setup

### 1. PostgreSQL — create the database and user

```sql
CREATE USER movie_user WITH PASSWORD '1234';
CREATE DATABASE movie_db OWNER movie_user;
GRANT ALL PRIVILEGES ON DATABASE movie_db TO movie_user;
```

### 2. Configure `application.properties`

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/movie_db
spring.datasource.username=movie_user
spring.datasource.password=1234
```

### 3. Run

```bash
./gradlew bootRun
```

API runs at `http://localhost:8080`

## Swagger

```
http://localhost:8080/swagger-ui/index.html
```

## Auth

Login to get a JWT token:

```
POST /api/auth/login
```

Then pass it in the header:

```
Authorization: Bearer <token>
```

---

## Endpoints

### Auth
| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/auth/register` | Register |
| POST | `/api/auth/login` | Login |

### Movies
| Method | Endpoint | Description |
|---|---|---|
| GET | `/api/movies` | Get all movies |
| GET | `/api/movies/{id}` | Get movie by ID |
| POST | `/api/movies` | Add a movie |
| PUT | `/api/movies/{id}` | Update a movie |
| DELETE | `/api/movies/{id}` | Delete a movie |
| GET | `/api/movies/search?q=` | Search by title |

## Movie Fields

- `title`
- `director`
- `genre`
- `releaseYear`
- `imdbRating`

## Project Structure

```
config/       → Security, Swagger
controller/   → AuthController, MovieController
dto/          → MovieDTO, UserDTO
entity/       → Movie, User
enums/        → Genre etc.
exception/    → Error handling
repository/   → JPA repositories
security/     → JWT filter
service/      → MovieService, UserService
```
