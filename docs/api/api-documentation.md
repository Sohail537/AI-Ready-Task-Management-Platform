# API Documentation

## 1. Overview

The backend exposes REST APIs through Spring Boot.

Base URL:

http://localhost:8080

The frontend communicates with these endpoints using HTTP requests and JSON responses.

## 2. Health API

### Check Backend Health

```http
GET /api/health
```

Authentication: Public

Purpose:
Checks whether the backend health endpoint is accessible.

The actual response structure depends on the HealthController implementation.

## 3. Authentication APIs

### Register User

```http
POST /api/users
Content-Type: application/json
```

Authentication: Public

Purpose:
Creates a new user account.

The backend automatically assigns ROLE_USER.

### Login

Endpoint:

POST /api/auth/login

Description:

Authenticates a registered user and returns JWT authentication data.

Request Body:

| Field | Type | Required |
|---|---|---|
| email | String | Yes |
| password | String | Yes |

Successful Response:

| Field | Type | Description |
|---|---|---|
| userId | Number | Authenticated user ID |
| email | String | User email |
| accessToken | String | JWT access token |
| tokenType | String | Token type |
| expiresIn | Number | Token lifetime in seconds |
| message | String | Response message |

Example:

{
  "userId": 2,
  "email": "user@example.com",
  "accessToken": "REDACTED",
  "tokenType": "Bearer",
  "expiresIn": 900,
  "message": "Login successful"
}

Frontend Integration:

- Login API implemented in authService.ts.
- Login form implemented in LoginForm.tsx.
- Authentication state managed using Redux Toolkit.
- Successful login redirects to /dashboard.

## 4. User APIs

### Get All Users

```http
GET /api/users
```

Authorization: ROLE_ADMIN

### Get User by ID

```http
GET /api/users/{id}
```

Authorization: ROLE_ADMIN

These endpoints are restricted to administrators.

## 5. Task APIs

All task endpoints require authentication.

Task access is restricted to the authenticated owner.

### Create Task

```http
POST /api/tasks
```

### Get Tasks

```http
GET /api/tasks
```

Supports the filtering, pagination and sorting capabilities implemented by the backend.

### Get Task by ID

```http
GET /api/tasks/{id}
```

### Update Task

```http
PUT /api/tasks/{id}
```

### Delete Task

```http
DELETE /api/tasks/{id}
```

## 6. Authorization Summary

| Method | Endpoint | Access |
|---|---|---|
| GET | /api/health | Public |
| POST | /api/users | Public |
| POST | /api/auth/login | Public |
| GET | /api/users | ROLE_ADMIN |
| GET | /api/users/{id} | ROLE_ADMIN |
| POST | /api/tasks | Authenticated |
| GET | /api/tasks | Authenticated |
| GET | /api/tasks/{id} | Authenticated, owner-scoped |
| PUT | /api/tasks/{id} | Authenticated, owner-scoped |
| DELETE | /api/tasks/{id} | Authenticated, owner-scoped |

## 7. Error Handling

Common HTTP status codes:

| Status | Description |
|---|---|
| 200 | Successful request |
| 201 | Resource created |
| 400 | Validation or bad request error |
| 401 | Unauthorized |
| 403 | Forbidden |
| 404 | Resource not found |

## 8. CORS

The backend allows the configured frontend development origin:

http://localhost:3000

CORS is configured centrally through Spring Security.

## 9. API Testing

Use Bruno to test:

- Health checks.
- User registration.
- Login and JWT generation.
- Authenticated task operations.
- User-specific task ownership.
- Administrator-only endpoints.
- Unauthorized and forbidden requests.

Note:
Verify exact request DTO fields, query parameters, response structures and endpoint mappings against the current controllers and DTOs before treating this document as a complete API contract.
