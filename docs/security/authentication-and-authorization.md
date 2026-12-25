# Authentication and Authorization

## 1. Overview

The application uses Spring Security and JSON Web Tokens (JWT) to secure backend APIs.

Authentication identifies the user, while authorization determines which operations the authenticated user can perform.

## 2. Password Security

- User passwords are hashed using BCrypt.
- Plain-text passwords are not stored in the database.
- Password hashes are excluded from user response DTOs.

## 3. Registration

Registration is publicly accessible.

During registration:

1. The application validates the registration request.
2. It checks whether the email already exists.
3. The password is hashed using BCrypt.
4. The application automatically assigns ROLE_USER.
5. The user is persisted in the database.

Users cannot assign themselves administrative roles through registration requests.

## 4. Login and JWT Authentication

During login:

1. The user provides email and password.
2. Spring Security authenticates the credentials.
3. The backend generates a JWT.
4. The client receives the authentication response.
5. The client sends the JWT with subsequent protected API requests.

Authenticated requests use:

```http
Authorization: Bearer <JWT_TOKEN>
```

## Frontend Authentication

The frontend integrates with the backend authentication API.

### Login Endpoint

POST /api/auth/login

Request:

{
  "email": "user@example.com",
  "password": "password"
}

Successful response:

{
  "userId": 2,
  "email": "user@example.com",
  "accessToken": "REDACTED",
  "tokenType": "Bearer",
  "expiresIn": 900,
  "message": "Login successful"
}

### Frontend Authentication Handling

1. Login credentials are submitted through LoginForm.
2. authService sends the request to Spring Boot.
3. The returned access token is dispatched to Redux.
4. User information is stored in the authentication slice.
5. The frontend redirects the user to the dashboard.

### Token Storage

The access token is currently stored in Redux memory.

Consequences:
- Redux state resets on browser refresh.
- The token is not persisted in localStorage.
- A new authentication flow will be required after a full reload.

### Important Security Considerations

- Frontend authentication state is not a security boundary.
- Backend JWT validation remains mandatory.
- Backend role-based authorization remains authoritative.
- Passwords must never be stored in Redux.
- Access tokens must not be logged or exposed in application logs.
- Token expiration and refresh handling must be implemented.a

## 5. JWT Validation

The JWT authentication filter:

1. Extracts the token from the Authorization header.
2. Validates the token.
3. Retrieves the associated user details.
4. Loads the user's authorities.
5. Places the authenticated identity into the SecurityContext.

The application uses the authenticated identity rather than trusting a user ID supplied by the client.

## 6. Role-Based Access Control

The application currently supports:

| Role | Description |
|---|---|
| ROLE_USER | Standard authenticated user |
| ROLE_ADMIN | Administrator |

Roles are persisted in the roles table.

The many-to-many relationship between users and roles is maintained through the user_roles join table.

## 7. Authorization Rules

Current security policy:

| Resource | Access |
|---|---|
| GET /api/health | Public |
| POST /api/users | Public |
| POST /api/auth/login | Public |
| GET /api/users | ROLE_ADMIN |
| GET /api/users/{id} | ROLE_ADMIN |
| Task APIs | Authenticated users, owner-scoped |

Verify exact controller mappings when changing endpoint paths or methods.

## 8. Task Ownership

Task access is restricted using the authenticated user's identity.

- Users can access their own tasks.
- The user ID is derived from the security context.
- Clients cannot access another user's tasks by modifying request parameters.
- Administrators do not automatically bypass task ownership restrictions.

Cross-user task access is currently handled through user-scoped repository lookups.

## 9. HTTP Security Responses

| Status | Meaning |
|---|---|
| 200 | Request successful |
| 201 | Resource created |
| 400 | Invalid request |
| 401 | Authentication missing or invalid |
| 403 | Authenticated user lacks permission |
| 404 | Requested resource not found |

## 10. CORS Configuration

The frontend and backend use different origins during local development.

Frontend:
http://localhost:3000

Backend:
http://localhost:8080

Spring Security uses a centralized CorsConfigurationSource.

The configuration specifies:

- Allowed origin: http://localhost:3000
- Allowed methods: GET, POST, PUT, PATCH, DELETE, OPTIONS
- Allowed headers: Authorization, Content-Type, Accept
- Credentials: disabled

The CORS configuration is enabled in the Spring Security filter chain.

CORS controls browser cross-origin access. It does not replace authentication or authorization.

For production, the allowed origin must be updated to the deployed frontend domain.

## 11. Security Considerations

- Never store passwords in plain text.
- Never commit JWT secrets.
- Validate JWT expiration and signatures.
- Enforce authorization on the backend.
- Do not trust client-provided user IDs.
- Restrict CORS to trusted origins.
- Protect future HTTP methods with explicit authorization rules.
- Audit administrative role changes.
