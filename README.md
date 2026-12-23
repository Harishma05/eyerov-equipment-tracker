# EyeROV Equipment Tracker

A small full-stack inventory app for tracking underwater robotics equipment. It includes a Spring Boot REST API, PostgreSQL persistence, a browser UI, HTTP Basic login, and live WebSocket updates for every connected tab.

## Run with Docker Compose

Requirements: Docker Desktop with the Linux engine running.

From the repository root:

```powershell
docker compose up --build
```

Open http://localhost:8080. Log in using the APP_USERNAME and APP_PASSWORD values configured in your local .env file. Keep your .env file private and never commit it to Git. The Compose database uses a named volume called `equipment-data` so its contents persist when containers stop.

To stop the app and database while keeping the volume, press Ctrl+C and run `docker compose down`. Do not add `-v` if you want to keep database data.

## Run the backend against a local PostgreSQL database

Create a PostgreSQL database and role named `equipment_tracker` and `equipment_user`, or point the app at an existing database. In PowerShell, set:

```powershell
$env:DATABASE_URL = "jdbc:postgresql://localhost:5432/equipment_tracker"
$env:DATABASE_PASSWORD = "your-postgres-password"
$env:APP_USERNAME = "operator"
$env:APP_PASSWORD = "choose-a-login-password"
cd backend
./mvnw.cmd spring-boot:run
```

The datasource defaults to `jdbc:postgresql://localhost:5432/equipment_tracker` with username `equipment_user`. Set DATABASE_PASSWORD through an environment variable before starting the application. Set APP_USERNAME and APP_PASSWORD to configure the application login.

## Features and API

The UI is served at `/`. It supports adding, editing, deleting, searching, and listing equipment. Valid statuses can be entered as operational labels such as `Available`, `In Use`, and `Maintenance`.

All REST endpoints require HTTP Basic authentication using the configured app login:

| Method | Endpoint | Result |
| --- | --- | --- |
| `GET` | `/api/equipment` | List equipment |
| `POST` | `/api/equipment` | Create equipment |
| `PUT` | `/api/equipment/{id}` | Update equipment |
| `DELETE` | `/api/equipment/{id}` | Delete equipment |

Create and update request body:

```json
{"name":"BlueROV2","type":"Underwater ROV","status":"Available"}
```

WebSocket clients connect to `/ws/equipment`. Each create, update, or delete broadcasts a JSON event with an `action` and the affected `equipment`, so other browser tabs refresh their list immediately.

## Structure

- `backend/src/main/java/com/eyerov/equipmenttracker`: REST controller, JPA model and repository, security, and WebSocket event handling.
- `backend/src/main/resources/static/index.html`: responsive single-page interface.
- `docker-compose.yml`: PostgreSQL and app services with a persistent named volume.
