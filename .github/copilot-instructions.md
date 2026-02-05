# Copilot instructions for understandingloan

Short, focused guide to help AI coding agents make productive, low-risk edits.

## Architecture (big picture)
- Backend: Spring Boot (Java 17, parent 3.2.0) in `src/main/java/com/loan/understandingloan`.
  - MVC-style layout: `controller/` (REST), `service/` (business logic), `repository/` (Spring Data JPA), `model/` (entities).
  - Controllers expose REST endpoints under `/api/*` (example: `CustomerController` maps `/api/customers`).
- Frontend: React + Vite in `frontend/` (ESM, `frontend/src`).
  - API client: `frontend/src/api/api.js` uses `axios` with baseURL `http://localhost:8080/api` and reads `token` from `localStorage`.

## Key integration points
- Backend <-> DB: `pom.xml` includes `mysql-connector-j`; DB config in `src/main/resources/application.properties`.
  - Note: `spring.jpa.hibernate.ddl-auto=update` is enabled (schema auto-update).
- Frontend <-> Backend: CORS is configured in `CorsConfig.java` and `application.properties` to allow `http://localhost:5173` (Vite dev port).
- Auth pattern: frontend sets `Authorization: Bearer <token>` via axios interceptor; however there is no Spring Security configuration (dev auto-excluded in properties).

## Local dev / common commands
- Start backend (dev):
  - `mvn spring-boot:run` (runs on `server.port=8080`)
  - Or `mvn package` then `java -jar target/understandingloan-0.0.1-SNAPSHOT.jar`
- Start frontend (dev):
  - `cd frontend` then `npm install` then `npm run dev` (Vite default port 5173)
- Tests: `mvn test` for backend; `npm run lint` for frontend linting.

## Project-specific conventions & patterns
- Controller endpoints return entity objects directly (no DTO layer present). Follow existing pattern when adding simple endpoints.
- Service layer methods are minimally named: `save`, `getAll`, `getById`, `delete`. Search `service/` to match signatures.
- Dependency injection uses `@Autowired` field injection in controllers (follow existing style when adding quick code, but prefer constructor injection for larger refactors and ask before changing style).
- Lombok is declared optional in `pom.xml`; check model classes for Lombok annotations before editing fields or constructors.

## When modifying APIs or frontend calls
- Update `frontend/src/api/api.js` baseURL or headers if backend path changes.
- If adding new REST paths, follow the `/api/<resource>` pattern and update CORS origins in `CorsConfig.java` only if needed for new host/port.

## Notable files to inspect for context
- `pom.xml` — dependencies and Java version
- `src/main/resources/application.properties` — DB, CORS, server port, and security exclusion
- `src/main/java/com/loan/understandingloan/controller/*` — REST surface (example: `CustomerController.java`)
- `frontend/src/api/api.js` — axios client and token usage

## Small examples
- Example backend endpoint pattern: `@RequestMapping("/api/customers")` with `@GetMapping`, `@PostMapping` as in `CustomerController.java`.
- Example frontend call: `api.get('/customers')` (uses axios instance in `frontend/src/api/api.js`).

If any section is unclear or you want more examples (e.g., sample change to add a new entity), tell me which area to expand. I'll iterate.
