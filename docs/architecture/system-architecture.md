# System Architecture

## 1. Overview

The AI-Ready Enterprise Task Management Platform follows a frontend-backend separated architecture.

The Next.js frontend communicates with the Spring Boot backend through REST APIs. The backend handles business logic, authentication, authorization and persistence.

PostgreSQL is used as the primary relational database.

## 2. High-Level Architecture

```text
+-----------------------------+
|       Next.js Frontend      |
|                             |
| React + TypeScript          |
| Tailwind CSS                |
|                             |
+--------------+--------------+
               |
               | HTTP / JSON
               | REST APIs
               v
+-----------------------------+
|      Spring Boot Backend    |
|                             |
| Controllers                 |
| Services                    |
| Repositories                |
| Spring Security             |
| JWT Authentication         |
| RBAC                        |
+--------------+--------------+
               |
               | JPA / Hibernate
               v
+-----------------------------+
|         PostgreSQL          |
|                             |
| Users                       |
| Tasks                       |
| Roles                       |
| User Roles                  |
+-----------------------------+
```

## 3. Backend Architecture

The backend follows a layered architecture.

### Controller Layer
- Receives HTTP requests.
- Validates incoming request data.
- Delegates operations to services.
- Returns HTTP responses.

### Service Layer
- Contains business logic.
- Enforces application rules.
- Coordinates repository operations.
- Handles user-specific task ownership.

### Repository Layer
- Uses Spring Data JPA.
- Communicates with PostgreSQL.
- Provides database access methods.

### DTO and Mapper Layer
- Separates API request/response models from entities.
- Controls which fields are exposed to clients.
- Converts between entities and DTOs.

### Security Layer
- Authenticates users using JWT.
- Loads user authorities.
- Enforces role-based permissions.
- Provides the authenticated user identity.

## 4. Frontend Architecture

The frontend uses Next.js with the App Router.

React components are responsible for rendering the interface and managing UI interactions.

TypeScript provides static type checking.

The frontend communicates with Spring Boot using HTTP requests.

Planned state-management responsibilities:

- Redux Toolkit: Client-side global state.
- TanStack Query: Server state and API caching.

## 5. Request Flow

1. A user interacts with the Next.js interface.
2. The frontend sends an HTTP request.
3. Spring Security processes authentication and authorization.
4. The request reaches the appropriate controller.
5. The service executes business logic.
6. The repository accesses PostgreSQL when required.
7. The backend returns a response.
8. The frontend displays the result.

## 6. Cross-Origin Communication

The frontend and backend run on different local origins:

- Frontend: http://localhost:3000
- Backend: http://localhost:8080

Spring Security is configured with centralized CORS support to permit requests from the frontend origin.

Only explicitly configured origins, methods and headers should be allowed.

## 7. Future Architecture Enhancements

- Automated unit and integration testing.
- Centralized frontend API layer.
- Redux Toolkit and TanStack Query integration.
- Caching and performance improvements.
- AI-powered services.
- Monitoring and deployment infrastructure.

## 8 Frontend and Backend Communication

The application follows a client-server architecture.

The Next.js frontend communicates with the Spring Boot backend
through REST APIs.

## 9 Frontend Responsibilities
- Render application UI.
- Manage component-level state.
- Manage shared client-side state using Redux Toolkit.
- Send HTTP requests to backend APIs.
- Handle authentication-related UI state.
- Display API responses and errors.

## 10 Backend Responsibilities
- Expose REST APIs.
- Authenticate users.
- Generate JWT access tokens.
- Validate JWT tokens.
- Enforce role-based authorization.
- Manage business logic and persistence.

## 11 Authentication Flow

1. User submits login credentials through the Next.js login form.
2. Frontend sends a POST request to `/api/auth/login`.
3. Spring Boot validates the credentials.
4. Backend generates and returns an access token.
5. Frontend stores the access token and user information in Redux.
6. User is redirected to the dashboard.

The frontend is responsible for presentation and client-side
state management. Backend authorization remains authoritative.