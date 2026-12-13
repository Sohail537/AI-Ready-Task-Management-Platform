# ADR-002: Defer AI integration

- Status: Accepted
- Decision: Do not require paid API keys, a local LLM, or AI infrastructure for the core application.
- Context: Core CRUD, authentication, authorization, ownership and testing should be stable first.
- Consequences: AI-related package/module may remain an empty extension point until a later phase.
