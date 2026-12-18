# Project Changelog

This document tracks significant project milestones.

## Backend Development

### Core Task Management

- Created the Spring Boot backend.
- Integrated PostgreSQL.
- Implemented Task entity and repository.
- Implemented service and controller layers.
- Added DTOs and mapping logic.
- Implemented task CRUD operations.
- Added validation and global exception handling.
- Implemented filtering, pagination and sorting.

### User Management

- Introduced User entity and repository.
- Implemented user registration.
- Added password hashing using BCrypt.
- Implemented login and authentication.

### JWT Authentication

- Integrated JWT-based authentication.
- Added JWT authentication filter.
- Implemented authenticated user identity retrieval.
- Restricted task access to the authenticated owner.

### Role-Based Access Control

- Introduced Role entity and repository.
- Added ROLE_USER and ROLE_ADMIN.
- Implemented the user-role many-to-many relationship.
- Automatically assigned ROLE_USER during registration.
- Added role initialization and existing-user migration support.
- Restricted user-management GET APIs to administrators.
- Verified RBAC authorization scenarios through Step 24.16.

### Backend and Frontend Integration

- Configured centralized CORS support in Spring Security.
- Allowed the local Next.js frontend origin.
- Enabled CORS processing in the security filter chain.

## Frontend Development

### Next.js Foundation

- Initialized the Next.js application.
- Configured TypeScript.
- Established the App Router structure.
- Integrated initial frontend styling.

### React Fundamentals

- Learned functional components.
- Practiced JSX and TSX.
- Implemented props.
- Practiced useState.
- Learned useEffect.
- Integrated a basic REST API request using fetch.

### Backend Health Integration

- Created the backend status checker component.
- Integrated the backend health endpoint.
- Implemented loading, success and failure states.
- Added retry functionality.
- Configured CORS to allow frontend-backend communication.

## Planned Milestones

- Complete comprehensive RBAC edge-case testing and architecture review.
- Add JUnit and Mockito automated backend tests.
- Introduce Redux Toolkit.
- Introduce TanStack Query.
- Integrate shadcn/ui components.
- Implement authentication pages.
- Implement task management UI.
- Add frontend unit and end-to-end tests.
- Introduce advanced backend and AI capabilities.
