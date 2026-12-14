# DevConnect — Spring Boot Lab 01 (Batch A)

Completed **Developer** and **Project** modules for the DevConnect API using Spring Boot, Spring Data JPA, PostgreSQL, and request/response DTOs at the API boundary.

## Group
- **Batch / Group:** Batch A (Starter: `DevConnect-2`)

## Setup & Database Configuration

1. **Prerequisites:** Java 17+, Maven Wrapper (`./mvnw` or `mvnw.cmd`), and PostgreSQL 16+.
2. **Create the local PostgreSQL role and database:**
   ```sql
   CREATE USER devconnect_a WITH PASSWORD 'your_local_password';
   CREATE DATABASE devconnecta OWNER devconnect_a;
   ```
3. **Configure environment variables** (do not commit passwords to `application.properties`):
   ```bash
   export DB_URL=jdbc:postgresql://localhost:5432/devconnecta
   export DB_USERNAME=devconnect_a
   export DB_PASSWORD=your_local_password
   ```
   On Windows PowerShell:
   ```powershell
   $env:DB_URL="jdbc:postgresql://localhost:5432/devconnecta"
   $env:DB_USERNAME="devconnect_a"
   $env:DB_PASSWORD="your_local_password"
   ```
4. **Run the application:**
   ```bash
   ./mvnw spring-boot:run
   ```
   The server starts on `http://localhost:8080`.

## API Endpoints

### Developer Module (`/api/v1/developers`)
| Method | Endpoint | Description | Success Status |
| :--- | :--- | :--- | :--- |
| `POST` | `/api/v1/developers` | Create a new developer | `201 Created` |
| `GET` | `/api/v1/developers` | List all developers | `200 OK` |
| `GET` | `/api/v1/developers/{id}` | Get developer by ID | `200 OK` / `404 Not Found` |
| `PUT` | `/api/v1/developers/{id}` | Full update of developer | `200 OK` / `404 Not Found` |
| `PATCH` | `/api/v1/developers/{id}` | Partial update of developer | `200 OK` / `404 Not Found` |
| `GET` | `/api/v1/developers/search?skill=...` | Case-insensitive skill search | `200 OK` |

### Project Module (`/api/v1/projects`)
| Method | Endpoint | Description | Success Status |
| :--- | :--- | :--- | :--- |
| `POST` | `/api/v1/projects` | Create a new project | `201 Created` |
| `GET` | `/api/v1/projects` | List all projects | `200 OK` |
| `GET` | `/api/v1/projects/{id}` | Get project by ID | `200 OK` / `404 Not Found` |
| `PUT` | `/api/v1/projects/{id}` | Full update of project | `200 OK` / `404 Not Found` |
| `PATCH` | `/api/v1/projects/{id}` | Partial update of project | `200 OK` / `404 Not Found` |
| `GET` | `/api/v1/projects/search?skill=...` | Case-insensitive `techStack` skill search | `200 OK` |
| `GET` | `/api/v1/projects/developers/{id}` | Projects owned or joined by developer | `200 OK` / `404 Not Found` |

## DTO Contracts & Update Semantics

- **Server-controlled fields:** `id`, `projectId`, `createdAt`, `updatedAt`, and `joinedAt` are managed by the server/JPA lifecycle hooks and are not accepted in request DTOs.
- **Bounded relationships:**
  - `DeveloperResponseDTO` returns `skills` as `List<String>`, `activeProjectCount` as `int`, and `ownedProjectIds` as `List<Long>`.
  - `ProjectResponseDTO` returns `owner` as `DeveloperSummaryResponseDTO` (`id`, `name`, `email`) and `members` as `List<ProjectMemberResponseDTO>` (`developerId`, `developerName`, `developerEmail`, `role`, `joinedAt`).
- **PUT vs. PATCH:**
  - `PUT` (`UpdateDeveloperRequestDTO`, `UpdateProjectRequestDTO`) replaces all mutable fields with the values in the request body.
  - `PATCH` (`PatchDeveloperRequestDTO`, `PatchProjectRequestDTO`) updates only non-null fields. **Omitted or explicit `null` fields in PATCH requests are ignored and leave existing values unchanged.**

### Request/Response Fields
- **Developer (`CreateDeveloperRequestDTO` / `UpdateDeveloperRequestDTO` / `PatchDeveloperRequestDTO`):** `name`, `phoneNumber`, `email`, `bio`, `skills` (`List<String>`), `yearsOfExperience` (`Double`), `githubUrl`, `linkedInUrl`.
- **Developer (`DeveloperResponseDTO`):** `id`, `name`, `phoneNumber`, `email`, `bio`, `skills`, `yearsOfExperience`, `githubUrl`, `linkedinUrl`, `activeProjectCount`, `ownedProjectIds`, `createdAt`, `updatedAt`.
- **Project (`CreateProjectRequestDTO` / `UpdateProjectRequestDTO` / `PatchProjectRequestDTO`):** `projectTitle`, `description`, `techStack` (`List<String>`), `ownerId` (`Long`), `githubUrl`, `members` (`List<{ developerId, role }>`).
- **Project (`ProjectResponseDTO`):** `projectId`, `projectTitle`, `description`, `techStack`, `owner`, `members`, `githubUrl`, `createdAt`.

## Verification Performed
- Compiled and ran against local PostgreSQL 17 (`devconnecta`) with `./mvnw spring-boot:run`.
- Verified `POST`, `GET` (all, by ID, unknown ID `404`), `PUT`, and `PATCH` (confirming untouched fields remain unchanged) for both `Developer` and `Project`.
- Verified duplicate email/phone (`409 Conflict`), duplicate project title per owner (`409 Conflict`), and unknown owner/developer ID (`404 Not Found`).
- Verified case-insensitive skill search (matching and non-matching) for both modules, and `GET /api/v1/projects/developers/{id}` for both owners and members.
- Verified data persistence in PostgreSQL across an application restart.
- Postman collection included at `DevConnect_Lab01_Postman_Collection.json`.
