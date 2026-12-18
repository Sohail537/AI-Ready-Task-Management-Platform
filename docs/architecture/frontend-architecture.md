# Frontend Architecture

## 1. Overview

The frontend is developed using Next.js, React and TypeScript.

It is responsible for user interaction, presentation, client-side state and communication with the Spring Boot backend.

## 2. Technology Stack

| Technology | Responsibility |
|---|---|
| Next.js | React framework and application routing |
| React | Component-based UI |
| TypeScript | Static type checking |
| Tailwind CSS | Utility-first styling |
| shadcn/ui | Reusable UI components |
| Redux Toolkit | Global client state |
| TanStack Query | Server state and API caching |
| Axios | HTTP client, if adopted |
| React Hook Form | Form state management |
| Zod | Data validation |

The technologies listed for future use are planned dependencies, not necessarily implemented yet.

## 3. Application Structure

The application uses the Next.js App Router and src directory.

Expected initial structure:

```text
frontend/
├── public/
├── src/
│   ├── app/
│   │   ├── layout.tsx
│   │   ├── page.tsx
│   │   └── globals.css
│   │
│   └── components/
│       └── dashboard/
│           └── backend-status.tsx
│
├── package.json
├── tsconfig.json
└── next.config.ts
```

This structure will evolve as additional features are introduced.

## 4. React Fundamentals

The frontend learning milestones cover:

- Functional components.
- JSX and TSX.
- Props.
- TypeScript types and interfaces.
- useState for component state.
- Event handling.
- useEffect for side effects.
- Asynchronous JavaScript.
- REST API integration.

## 5. API Integration

The frontend communicates with the backend using HTTP requests.

The initial backend health-check component uses the browser fetch API.

Example:

```tsx
const response = await fetch(
  "http://localhost:8080/api/health"
);

if (!response.ok) {
  throw new Error("Backend request failed");
}

const data = await response.json();
```

The application handles request failures and updates the UI based on the result.

## 6. State Management Strategy

### Redux Toolkit

Intended for client-side global state, such as:

- Authentication UI state.
- Current user information.
- Application preferences.

### TanStack Query

Intended for server state, such as:

- Task lists.
- User data.
- API caching.
- Loading and error states.
- Mutations and query invalidation.

These tools have different responsibilities and should not duplicate each other's work.

## 7. API Communication

The frontend communicates with the backend using REST APIs.

Local development origins:

- Next.js: http://localhost:3000
- Spring Boot: http://localhost:8080

CORS is configured in Spring Security to permit the frontend origin.

## 8. Development Principles

- Build reusable components.
- Use TypeScript for API models and component props.
- Separate UI components from API logic.
- Handle loading, success and error states.
- Avoid unnecessary global state.
- Keep API configuration centralized as the application grows.
- Test components and important user workflows.

## 9. Future Frontend Modules

- Authentication pages.
- Task dashboard.
- Task creation and editing.
- Task filtering and pagination.
- User profile.
- Admin dashboard.
- Responsive layouts.
