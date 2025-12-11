# Repository Guidelines

## Project Structure & Module Organization
- Java sources live under `src/main/java/com/rajeshkawali`, grouped by concern (`controller`, `service`, `authentication`, `config`, `dto`, `entity`, `repository`, `exception`, `util`, `constant`).
- Application entry point: `src/main/java/com/rajeshkawali/SpringbootApplication.java`.
- API/security configuration: `src/main/java/com/rajeshkawali/config`.
- Persistence and DTO models: `src/main/java/com/rajeshkawali/entity` and `src/main/java/com/rajeshkawali/dto`.
- Tests mirror packages in `src/test/java/com/rajeshkawali` with controller/service coverage.
- Runtime configuration is in `src/main/resources/application.properties` (port 8181, H2 in-memory DB, Swagger paths).

## Build, Test, and Development Commands
- `./mvnw clean verify` — full build with tests and JaCoCo coverage report in `target/site/jacoco`.
- `./mvnw test` — run unit tests (JUnit 5 + Mockito + Spring Test).
- `./mvnw spring-boot:run` — start the API locally on port 8181; Swagger UI at `/api-documentation`, H2 console at `/h2-console`.
- Add `-DskipTests` to build quickly when you are not touching runtime logic.

## Coding Style & Naming Conventions
- Java 17, Spring Boot 3. Use 4-space indentation and standard brace style as in existing controllers/services.
- Package names are lowercase; classes use PascalCase; methods/fields use camelCase.
- Prefer constructor injection; Lombok is available for builders/data where already used.
- Keep controllers thin, delegate to services, and centralize constants under `com.rajeshkawali.constant`.
- Use `ResponseStatus` helpers for consistent error responses instead of ad-hoc exceptions.

## Testing Guidelines
- Tests live beside matching packages under `src/test/java`; name classes with `*Test` or `*Tests`.
- Use JUnit 5 (`@Test`) and Mockito for stubbing; Spring test slices (`@WithMockUser`, context extensions) already set up.
- Aim to cover controllers and services; DTOs/entities/config are excluded from coverage by JaCoCo filters.
- For new endpoints, add controller tests verifying HTTP status and delegate interactions.

## Commit & Pull Request Guidelines
- Follow short, imperative commit subjects (e.g., `Add JWT refresh guard`, `Fix customer lookup nulls`); keep under ~70 chars.
- Include clear PR descriptions: scope, rationale, testing performed (`./mvnw test`), and screenshots/log snippets when changing endpoints or auth flow.
- Link issues or tasks when available; call out schema/security changes explicitly and include steps to migrate data if needed.

## Security & Configuration Tips
- Secrets are stored in `application.properties` for local use; never commit real production keys. Prefer environment overrides when adding new secrets.
- JWT settings and H2 DB are for development only; document any new external dependencies or ports in the README and this guide.
