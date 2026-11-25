# Blog Platform

A Spring Boot REST API for managing blog posts, categories, and tags. The API is served on port `8083` with the `/api/v1` prefix.

## Requirements

- Java 17 or newer
- Docker Compose

## Local setup

Set the database password and a JWT signing secret in the current PowerShell session. Use a unique random JWT secret of at least 32 bytes.

```powershell
$env:DB_PASSWORD = "choose-a-local-database-password"
$env:JWT_SECRET = [Convert]::ToBase64String([Security.Cryptography.RandomNumberGenerator]::GetBytes(32))
docker compose up -d db
.\mvnw.cmd spring-boot:run
```

The application connects to the `blog` PostgreSQL database on `localhost:5432`. Keep credentials in environment variables; do not commit them.

To optionally create a development login user at startup, set both `DEV_USER_EMAIL` and `DEV_USER_PASSWORD` before starting the application. No test user is created when these variables are unset.

## Build

```powershell
.\mvnw.cmd clean compile
```

## API

| Method | Path | Access | Description |
|---|---|---|---|
| `POST` | `/api/v1/auth/login` | Public | Authenticate and obtain a JWT |
| `GET` | `/api/v1/posts` | Public | List published posts |
| `GET` | `/api/v1/posts?categoryId={uuid}` | Public | List published posts in a category |
| `GET` | `/api/v1/posts?tagId={uuid}` | Public | List published posts with a tag |
| `GET` | `/api/v1/tags` | Public | List tags |
| `POST` | `/api/v1/tags` | JWT required | Create tags |
| `DELETE` | `/api/v1/tags/{id}` | JWT required | Delete a tag |
| `GET` | `/api/v1/categories` | Public | List categories |

Send authenticated requests with the header `Authorization: Bearer <token>`.
