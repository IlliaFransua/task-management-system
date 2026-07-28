# Task Management System

<p>
  <img src="https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white" alt="Java" />
  <img src="https://img.shields.io/badge/Spring-6DB33F?style=for-the-badge&logo=spring&logoColor=white" alt="Spring" />
  <img src="https://img.shields.io/badge/Gradle-02303A?style=for-the-badge&logo=gradle&logoColor=white" alt="Gradle" />
  <img src="https://img.shields.io/badge/Hibernate-59666C?style=for-the-badge&logo=hibernate&logoColor=white" alt="Hibernate" />
  <img src="https://img.shields.io/badge/H2_Database-4183C4?style=for-the-badge&logo=databricks&logoColor=white" alt="H2 Database" />
  <img src="https://img.shields.io/badge/JWT-000000?style=for-the-badge&logoColor=white" alt="JWT" />
  <img src="https://img.shields.io/badge/Lombok-9B30FF?style=for-the-badge" alt="Lombok" />
</p>

A REST API for task management, built with Spring. Users register,
create tasks, assign them to other users, drive tasks through a status lifecycle, and leave
comments. Authentication starts as stateless HTTP Basic and is extended with bearer-token
sign-in, so a user authenticates once and reuses the token. Authorization is resource-scoped:
what a caller may do to a task depends on whether they authored it, are assigned to it, or are
merely an authenticated observer.

The project was built in five stages, from user registration to a commentable, assignable task
board, and it passes the full Hyperskill test suite for every stage. The emphasis is on the
security and authorization model. The task domain itself is intentionally minimal and is not
the focus of this document.

## Tech stack

- Java, Spring Boot (Gradle build)
- Spring Web — REST endpoints
- Spring Security — HTTP Basic and JWT bearer-token authentication
- Spring Data JPA / Hibernate — persistence
- Bean Validation — request payload constraints
- JJWT (`io.jsonwebtoken`) — JWT creation, signing, and parsing
- Lombok — boilerplate reduction
- H2 — file-based database on disk

## Security

### Authentication

- **HTTP Basic** is the entry point. It authenticates registration-adjacent flows and the
  token-issuing endpoint.
- **Bearer token**: a user exchanges Basic credentials once at `POST /api/auth/token` for an
  access token, then presents it as `Authorization: Bearer <token>` on subsequent requests. The
  token is a signed JWT issued and verified with JJWT. A caller is resolved back to a user from
  its verified claims.
- Tokens carry a bounded expiration. An expired or unresolvable token yields **401
  Unauthorized**. Basic authentication remains accepted alongside bearer tokens.
- The email address is the login and is treated case-insensitively.
- Registration (`POST /api/accounts`) is open to anonymous callers. Every other endpoint
  requires authentication, and an unauthenticated request to a protected resource returns **401
  Unauthorized**.

### Authorization model

Authorization is per-resource rather than role-based. Any authenticated user is a first-class
participant – they can create tasks, list and filter all tasks, and comment on any task. What a
user may *change* about a task is constrained by their relationship to it:

| Action                 | Permitted principal         | Denied response |
|------------------------|-----------------------------|:---------------:|
| Create task            | any authenticated user      |        —        |
| List / filter tasks    | any authenticated user      |        —        |
| Assign / unassign task | task author only            |  403 Forbidden  |
| Change task status     | task author **or** assignee |  403 Forbidden  |
| Comment on task        | any authenticated user      |        —        |
| Read a task's comments | any authenticated user      |        —        |

A newly created task starts in status `CREATED` with no assignee. The author may assign it to a
registered user by email or clear the assignment back to `none`. Status transitions move among
`CREATED`, `IN_PROGRESS`, and `COMPLETED`.

## API surface

Authorization rules are in the model table above.

**Accounts & authentication**

- `POST /api/accounts` — register a new user. Open to anonymous callers.
- `POST /api/auth/token` — exchange HTTP Basic credentials for a bearer access token.

**Tasks**

- `GET /api/tasks` — list all tasks, newest-first, with per-task comment counts. Optional
  `author` and `assignee` query parameters filter the result (case-insensitive, combinable).
- `POST /api/tasks` — create a task, the caller becomes its author.
- `PUT /api/tasks/{taskId}/assign` — set or clear the task's assignee. Author only.
- `PUT /api/tasks/{taskId}/status` — advance the task's status. Author or assignee only.

**Comments**

- `GET /api/tasks/{taskId}/comments` — list a task's comments, newest-first.
- `POST /api/tasks/{taskId}/comments` — add a comment to a task.

## Build and run

```
./gradlew bootRun
```

## Origin

Built as the multi-stage **Task Management System** project on the Hyperskill Java backend track.
