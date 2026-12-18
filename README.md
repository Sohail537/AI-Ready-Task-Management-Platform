<!-- # AI-Ready Enterprise Task Management Platform

A full-stack task management application built with **Java, Spring Boot, React, TypeScript, and PostgreSQL**.

The project is being developed incrementally, starting with a well-structured modular monolith and progressing towards a production-ready application. The learning journey includes backend engineering, secure authentication, database design, SOLID principles, design patterns, system design, testing, and eventually microservices and AI integration.

> **Project status:** Active development  
> **Current phase:** Backend development – User authentication  
> **Architecture journey:** Modular Monolith → Production-Ready Application → Microservices  
> **AI integration:** Planned for a future phase

---

## Table of Contents

- [Overview](#overview)
- [Project Objectives](#project-objectives)
- [Features and Implementation Status](#features-and-implementation-status)
- [Technology Stack](#technology-stack)
- [Architecture](#architecture)
- [Project Structure](#project-structure)
- [Database Design](#database-design)
- [API Endpoints](#api-endpoints)
- [Prerequisites](#prerequisites)
- [Local Setup](#local-setup)
- [Environment Configuration](#environment-configuration)
- [Running the Application](#running-the-application)
- [API Testing](#api-testing)
- [Security](#security)
- [Engineering Practices](#engineering-practices)
- [Development Roadmap](#development-roadmap)
- [Documentation](#documentation)
- [Future Enhancements](#future-enhancements)
- [Contributing](#contributing)
- [License](#license)

---

## Overview

The AI-Ready Enterprise Task Management Platform is a full-stack application designed to help users manage tasks efficiently while demonstrating practical enterprise software development concepts.

The application starts with core task management functionality and gradually evolves to include user management, authentication, authorization, advanced backend architecture, a React frontend, production-readiness, and microservices.

The project emphasizes clean code, maintainable architecture, security, performance, and practical engineering decisions.

It is also a hands-on learning project covering real-world Java backend and full-stack development practices.

## Project Objectives

- Build a complete full-stack application using Java and modern web technologies.
- Develop RESTful APIs using Spring Boot.
- Implement relational database design using PostgreSQL.
- Apply SOLID principles and suitable design patterns.
- Understand authentication, authorization, and application security.
- Practise unit testing and integration testing.
- Learn system design through real implementation decisions.
- Improve database performance and API efficiency.
- Understand the transition from a modular monolith to microservices.
- Explore AI-powered application features in a later phase.

## Features and Implementation Status

### Implemented

- [x] Spring Boot application setup
- [x] PostgreSQL database integration
- [x] Task entity and database persistence
- [x] Task repository and service layers
- [x] DTOs and entity mapping
- [x] Create, retrieve, update, and delete task operations
- [x] Request validation
- [x] Centralized exception handling
- [x] User entity and repository
- [x] User registration API
- [x] User-specific task access foundation
- [x] Spring Security configuration foundation
- [x] Password hashing using BCrypt

### In Progress

- [ ] User login and authentication
- [ ] JWT-based authentication
- [ ] Authentication-based task ownership
- [ ] Role-based access control
- [ ] Automated backend testing

### Planned

- [ ] Advanced task filtering, pagination, and sorting enhancements
- [ ] React frontend with TypeScript
- [ ] Responsive user interface
- [ ] Redis caching
- [ ] Logging, monitoring, and application metrics
- [ ] API documentation using OpenAPI/Swagger
- [ ] Performance optimization
- [ ] CI/CD using GitHub Actions
- [ ] Production deployment
- [ ] Microservices architecture
- [ ] API Gateway
- [ ] Inter-service communication
- [ ] Messaging using RabbitMQ
- [ ] Resilience and fault tolerance
- [ ] AI-powered task management features

*The checklists will be updated as features are implemented and tested.*

## Technology Stack

### Backend

| Technology | Purpose |
|---|---|
| Java 21 | Backend programming language |
| Spring Boot 4.2.0 | Application framework |
| Spring Web | REST API development |
| Spring Data JPA | Database access |
| Hibernate | ORM |
| Spring Security | Application security |
| Jakarta Validation | Request validation |
| Maven | Dependency management and build |

### Database

| Technology | Purpose |
|---|---|
| PostgreSQL | Relational database |
| DBeaver | Database management |
| SQL | Database queries and operations |

### Frontend

| Technology | Purpose |
|---|---|
| React | UI development |
| TypeScript | Type-safe JavaScript |
| Tailwind CSS | Styling |

*Frontend implementation is planned.*

### Development and Testing Tools

| Tool | Purpose |
|---|---|
| Visual Studio Code | Code editor |
| Git | Version control |
| GitHub | Source code hosting |
| Bruno | API testing |
| JUnit 5 | Unit testing |
| Mockito | Mocking dependencies |
| GitHub Actions | Planned CI/CD |

## Architecture

The initial application follows a layered, modular monolith architecture.

```text
                  Client
                    |
                    v
              REST Controllers
                    |
                    v
                Services
                    |
                    v
              Repositories
                    |
                    v
                PostgreSQL
```

### Backend layers

**Controller Layer**
- Handles HTTP requests and responses.
- Performs request validation.
- Delegates business operations to services.

**Service Layer**
- Contains business logic.
- Coordinates repository operations.
- Applies application-level rules.

**Repository Layer**
- Handles database interactions.
- Uses Spring Data JPA.

**Entity Layer**
- Represents persistent database entities.

**DTO Layer**
- Defines request and response structures.
- Prevents direct exposure of internal entity models.

**Security Layer**
- Handles authentication and authorization.
- Will be extended with JWT and role-based access control.

### Planned architecture evolution

The project will progressively evolve towards a distributed microservices architecture after the modular monolith is implemented and understood.

## Project Structure

The intended repository structure is:

```text
ai-ready-task-management-platform/
│
├── backend/
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/com/taskmanager/
│   │   │   │   ├── config/
│   │   │   │   ├── controller/
│   │   │   │   ├── dto/
│   │   │   │   ├── entity/
│   │   │   │   ├── exception/
│   │   │   │   ├── mapper/
│   │   │   │   ├── repository/
│   │   │   │   ├── security/
│   │   │   │   ├── service/
│   │   │   │   └── TaskManagerApplication.java
│   │   │   └── resources/
│   │   │       └── application.properties
│   │   └── test/
│   ├── mvnw
│   ├── mvnw.cmd
│   └── pom.xml
│
├── frontend/
│
├── database/
│
├── docs/
│   ├── architecture/
│   ├── diagrams/
│   └── decisions/
│
├── api-tests/
│
├── .gitignore
└── README.md
```

*The structure will expand as frontend, testing, documentation, and microservices are introduced.*

## Database Design

PostgreSQL is used as the primary relational database.

### Current entities

**User**
- id
- name
- email
- password_hash

**Task**
- id
- title
- description
- status
- priority
- due_date
- created_at
- updated_at
- user_id

### Relationships

- One user can own multiple tasks.
- Each task can belong to one user.
- Tasks are associated with users through a many-to-one relationship.

A detailed ER diagram and database scripts will be maintained in the `docs/` and `database/` directories.

## API Endpoints

The following table summarizes the core APIs developed so far. Authentication requirements will evolve as JWT is introduced.

| Method | Endpoint | Purpose |
|---|---|---|
| GET | `/api/health` | Application health check |
| POST | `/api/users` | Register a user |
| GET | `/api/users` | Retrieve users |
| GET | `/api/users/{id}` | Retrieve a user |
| POST | `/api/tasks` | Create a task |
| GET | `/api/tasks` | Retrieve tasks |
| GET | `/api/tasks/{id}` | Retrieve a task |
| PUT | `/api/tasks/{id}` | Update a task |
| DELETE | `/api/tasks/{id}` | Delete a task |
| POST | `/api/auth/login` | Planned login endpoint |

*Some task endpoints currently use temporary user-ID-based scoping. This will be replaced with authenticated-principal-based ownership as authentication is completed.*

## Prerequisites

Install the following before running the application:

- Java Development Kit 21
- Node.js and npm (required when running the frontend)
- PostgreSQL
- Git
- Visual Studio Code or another Java-compatible editor
- Bruno (recommended for API testing)

Verify Java:

```powershell
java -version
```

Verify Git:

```powershell
git --version
```

Verify Node.js:

```powershell
node -v
npm -v
```

## Local Setup

### 1. Clone the repository

```bash
git clone https://github.com/YOUR_USERNAME/ai-ready-task-management-platform.git
```

Navigate to the project:

```bash
cd ai-ready-task-management-platform
```

### 2. Create the PostgreSQL database

Open PostgreSQL or DBeaver and execute:

```sql
CREATE DATABASE task_manager_db;
```

### 3. Configure environment variables

Set the database credentials before starting the backend.

PowerShell:

```powershell
$env:DB_USERNAME="postgres"
$env:DB_PASSWORD="YOUR_LOCAL_PASSWORD"
```

Replace the example values with your local PostgreSQL credentials.

### 4. Start the backend

Navigate to the backend directory:

```powershell
cd backend
```

Run the application using Maven Wrapper:

```powershell
.\mvnw.cmd spring-boot:run
```

The backend will start on the configured Spring Boot port, normally:

```text
http://localhost:8080
```

### 5. Test the application

Use Bruno to send requests to the backend APIs.

Example health check:

```http
GET http://localhost:8080/api/health
```

## Environment Configuration

Configure database connectivity through environment variables.

Example `application.properties` configuration:

```properties
spring.application.name=task-manager

spring.datasource.url=jdbc:postgresql://localhost:5432/task_manager_db
spring.datasource.username=${DB_USERNAME}
spring.datasource.password=${DB_PASSWORD}

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

The configuration above is a development example. Production configuration will use appropriate schema migrations, restricted logging, and environment-specific settings.

**Never commit actual passwords, API keys, JWT secrets, or other credentials.**

## Running the Application

Backend:

```powershell
cd backend
.\mvnw.cmd spring-boot:run
```

Run backend tests:

```powershell
.\mvnw.cmd test
```

Frontend instructions will be added after frontend implementation.

## API Testing

Bruno is used to test REST API functionality.

Testing includes:

- Successful API requests.
- Invalid request payloads.
- Validation failures.
- Missing resources.
- Duplicate email registration.
- Authentication failures.
- User-specific resource access.

API collections and environment templates will be maintained in `api-tests/`.

Do not commit real credentials or tokens in Bruno environment files.

## Security

Security is an important part of this project.

Current and planned security practices include:

- BCrypt password hashing.
- Server-side request validation.
- Centralized exception handling.
- Authentication using Spring Security.
- JWT-based authentication (planned).
- Role-based access control (planned).
- User-specific resource authorization.
- Avoiding exposure of sensitive user information.
- Secure management of application secrets.

The backend, rather than the frontend, is responsible for enforcing authorization.

## Engineering Practices

This project incorporates practical software engineering concepts throughout development.

### Clean Code and SOLID

- Single Responsibility Principle (SRP)
- Open/Closed Principle (OCP)
- Liskov Substitution Principle (LSP)
- Interface Segregation Principle (ISP)
- Dependency Inversion Principle (DIP)
- Constructor-based dependency injection
- Separation of concerns

### Backend Engineering

- REST API design
- Layered architecture
- DTO and mapper patterns
- Exception handling
- Request validation
- Database transactions
- JPA and Hibernate optimization
- Pagination and sorting
- API security

### Testing

- Unit testing with JUnit 5
- Mocking with Mockito
- Integration testing
- API testing with Bruno

### System Design

- High-level design (HLD)
- Low-level design (LLD)
- Database and ER diagrams
- UML diagrams
- Design patterns
- Caching and performance
- Scalability and reliability
- Distributed systems fundamentals

## Development Roadmap

The project is being implemented incrementally.

| Phase | Focus | Status |
|---|---|---|
| 1 | Environment and project setup | Completed |
| 2 | Core task management APIs | Completed |
| 3 | Validation and exception handling | Completed |
| 4 | User management and security | In progress |
| 5 | SOLID, design patterns and advanced backend architecture | Planned |
| 6 | Production-ready backend and testing | Planned |
| 7 | React frontend | Planned |
| 8 | System design and deployment | Planned |
| 9 | Microservices architecture | Planned |
| 10 | AI-powered enhancements | Future |

## Documentation

Project documentation will be maintained in `docs/`, including:

- Architecture diagrams
- Entity relationship diagrams
- API documentation
- Sequence diagrams
- Component diagrams
- Design decisions and architecture decision records (ADRs)
- Database design
- Deployment documentation

## Future Enhancements

Potential future capabilities include:

- Project and team management
- Task assignment and collaboration
- Task dependencies and scheduling
- Notifications
- Advanced analytics and dashboards
- Redis caching
- Event-driven communication
- Microservices
- AI-assisted task prioritization and recommendations

AI capabilities will be introduced only after the core application is stable. The core application will remain usable without an AI provider or API key.

## Contributing

This project is currently being developed as a guided engineering and learning project.

Suggestions, improvements, and constructive feedback are welcome.

## License

A license will be selected before the project is published for broader reuse.
 -->



# AI-Ready Enterprise Task Management Platform

A full-stack task management application built using Java, Spring Boot, PostgreSQL, Next.js and TypeScript. The project focuses on enterprise backend development, secure authentication, role-based authorization, frontend integration and future AI-powered capabilities.

## Project Goals

- Build a production-oriented full-stack application.
- Strengthen Java, Spring Boot and React/Next.js skills.
- Implement secure REST APIs and authentication.
- Apply software engineering principles and design patterns.
- Practice automated testing and API integration.
- Gradually introduce AI-powered task management features.

## Technology Stack

### Backend
- Java 21
- Spring Boot
- Spring Security
- Spring Data JPA
- Hibernate
- PostgreSQL
- JWT Authentication
- BCrypt Password Hashing
- Maven

### Frontend
- Next.js
- React
- TypeScript
- Tailwind CSS

### Planned Frontend Technologies
- Redux Toolkit
- TanStack Query
- shadcn/ui
- Axios
- React Hook Form
- Zod
- Vitest
- Playwright

### Development and Testing
- Git and GitHub
- Visual Studio Code
- DBeaver
- Bruno API Client

## Architecture

The application follows a frontend-backend separation.

- Next.js provides the user interface.
- Spring Boot handles business logic and REST APIs.
- Spring Security manages authentication and authorization.
- PostgreSQL stores application data.
- The frontend communicates with the backend through HTTP APIs.

See:
- [System Architecture](docs/architecture/system-architecture.md)
- [Frontend Architecture](docs/architecture/frontend-architecture.md)
- [Authentication and Authorization](docs/security/authentication-and-authorization.md)
- [API Documentation](docs/api/api-documentation.md)

## Implemented Features

### Backend
- Task CRUD operations.
- Task filtering, pagination and sorting.
- User registration and login.
- Password hashing using BCrypt.
- JWT-based authentication.
- Authenticated user identity management.
- User-specific task ownership.
- Role-based access control.
- ROLE_USER and ROLE_ADMIN.
- Admin-only user-management GET endpoints.
- Request validation and exception handling.
- Centralized CORS configuration for frontend integration.

### Frontend
- Next.js application foundation.
- TypeScript-based components.
- React component fundamentals.
- Props and state management fundamentals.
- useEffect and component lifecycle synchronization.
- Basic REST API integration using fetch.
- Backend health-check integration.

## Repository Structure

```text
AI-Ready-Task-Management-Platform/
├── backend/
├── frontend/
├── database/
├── api-tests/
├── docs/
│   ├── architecture/
│   ├── security/
│   └── api/
├── README.md
└── .gitignore
```

## Local Development Setup

### Backend

1. Install Java 21.
2. Install PostgreSQL.
3. Create the project database.
4. Configure backend application properties.
5. Start the Spring Boot application.

Default backend URL:

http://localhost:8080

### Frontend

1. Install Node.js and npm.
2. Navigate to the frontend directory.
3. Install dependencies.
4. Start the Next.js development server.

```bash
cd frontend
npm install
npm run dev
```

Default frontend URL:

http://localhost:3000

## Environment Configuration

Configure database credentials and JWT secrets using environment variables or local configuration.

Never commit passwords, JWT secrets or other sensitive credentials.

## Current Development Status

| Area | Status |
|---|---|
| Backend CRUD | Completed |
| User management | Implemented |
| JWT authentication | Implemented |
| Task ownership | Implemented |
| RBAC | Implemented through Step 24.16 |
| Backend security testing | RBAC authorization checks completed |
| Next.js foundation | Implemented |
| React fundamentals | Learning completed through Step 5 |
| Basic API integration | In progress |
| CORS configuration | Configured |
| Redux Toolkit | Planned |
| TanStack Query | Planned |
| shadcn/ui | Planned |
| Automated backend testing | Planned |
| Advanced AI features | Planned |

## Future Enhancements

- Automated backend testing with JUnit and Mockito.
- Advanced frontend state management.
- Improved task dashboard and user experience.
- Admin dashboard.
- Comprehensive frontend and backend testing.
- Performance optimization.
- AI-powered task recommendations and productivity features.

## Project Philosophy

This project is being developed incrementally with an emphasis on understanding the underlying concepts, writing maintainable code, testing functionality and applying real-world software engineering practices.
