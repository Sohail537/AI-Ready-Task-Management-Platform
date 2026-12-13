# ADR-001: Start with a modular monolith

- Status: Accepted
- Decision: Keep the first production-shaped version in one Spring Boot application with clear package boundaries.
- Context: The project is a guided learning build and the development laptop has limited memory.
- Consequences: Easier local setup and debugging; module boundaries must be respected so future extraction remains possible.
