# Architecture overview

## Initial architecture: modular monolith

A single Spring Boot deployment contains clear modules and layers. This keeps local development light while preserving boundaries that can later support service extraction.

```text
React + TypeScript + Tailwind
            |
         REST/JSON
            |
Spring Boot application
  | Controller -> Service -> Repository
  | Security (JWT + RBAC)
  | DTO / Mapper / Validation
            |
        PostgreSQL

Future extension: AI application service / Spring AI (not enabled yet)
```

## Security principles
- Public: health, registration and login.
- Authenticated: task operations.
- Authorization: task ownership enforced server-side; admin-only user-management reads guarded by `ROLE_ADMIN`.
- Passwords stored as BCrypt hashes; never return password hashes in response DTOs.

## Resource-conscious development
Use native PostgreSQL and run the backend/frontend only when needed. AI integration is deferred until core flows are stable.
