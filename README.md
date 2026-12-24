# EyeROV Equipment Tracker

A full-stack inventory management application for tracking underwater robotics equipment. Built with Spring Boot, PostgreSQL, HTML, CSS, and JavaScript, it supports equipment management, authentication, and real-time updates through WebSockets.

## Features

- Add, edit, delete, search, and view equipment.
- Store equipment records in PostgreSQL.
- Provide a custom login interface.
- Authenticate REST API requests using HTTP Basic authentication.
- Hash application passwords using BCrypt.
- Synchronize equipment changes across connected browser tabs using WebSockets.
- Authenticate WebSocket connections using temporary, single-use tokens.
- Validate equipment details before saving.
- Preserve equipment records using persistent PostgreSQL storage.

## Run with Docker Compose

### Requirements

- Docker Desktop with the Linux engine running.
- Docker Compose.

### 1. Configure environment variables

Create a `.env` file in the repository root (alongside `docker-compose.yml`).

Add the following configuration:

```env
DATABASE_PASSWORD=your-database-password
APP_USERNAME=operator
APP_PASSWORD=your-application-password
```

Replace the example passwords with your own.

**Important:** Keep the `.env` file private and never commit it to Git.

### 2. Start the application

Open PowerShell in the repository root and run:

```powershell
docker compose up --build -d
```

This command builds the Spring Boot application image and starts the application and PostgreSQL containers.

### 3. Access the application

Open:

**http://localhost:8081**

Log in using the application username and password configured in `.env`.

### 4. Database configuration

The Docker Compose configuration uses:

- Application host port: `8081`
- Application container port: `8080`
- PostgreSQL host port: `5433`
- PostgreSQL container port: `5432`
- Database name: `equipment_tracker`
- Database username: `equipment_user`

The application connects to PostgreSQL internally using the Docker service name `database`.

PostgreSQL records are stored in the persistent Docker volume `equipment-data`.

### 5. Stop the application

To stop and remove the containers while preserving database data:

```powershell
docker compose down
```

To stop the containers and delete the database volume as well:

```powershell
docker compose down -v
```

**Warning:** The second command permanently deletes the database volume and its stored equipment records.

## Run with Local PostgreSQL

### Requirements

- Java 17 or later.
- PostgreSQL.
- Maven Wrapper included in the repository.

### 1. Create the database

Create a PostgreSQL database named:

```sql
CREATE DATABASE equipment_tracker;
```

Create a database role:

```sql
CREATE USER equipment_user WITH PASSWORD 'your-postgres-password';
```

Grant database privileges:

```sql
GRANT ALL PRIVILEGES ON DATABASE equipment_tracker TO equipment_user;
```

### 2. Configure environment variables

In PowerShell, configure:

```powershell
$env:DATABASE_URL = "jdbc:postgresql://localhost:5432/equipment_tracker"
$env:DATABASE_PASSWORD = "your-postgres-password"
$env:APP_USERNAME = "operator"
$env:APP_PASSWORD = "your-application-password"
```

### 3. Start the backend

Navigate to the backend directory:

```powershell
cd backend
```

Run the application:

```powershell
.\mvnw.cmd spring-boot:run
```

### 4. Access the application

Open:

**http://localhost:8080**

Log in using the application credentials configured through the environment variables.

## REST API

All REST API endpoints require authentication.

| Method | Endpoint | Description |
|---|---|---|
| GET | `/api/equipment` | Retrieve all equipment |
| POST | `/api/equipment` | Add new equipment |
| PUT | `/api/equipment/{id}` | Update equipment |
| DELETE | `/api/equipment/{id}` | Delete equipment |
| POST | `/api/websocket-token` | Generate a temporary WebSocket authentication token |

### Example request body

```json
{
  "name": "BlueROV2",
  "type": "Underwater ROV",
  "status": "Available"
}
```

## Authentication

The application provides a custom login interface.

- Application credentials are configured using environment variables.
- Passwords are hashed using BCrypt.
- REST API requests are protected using HTTP Basic authentication.
- Unauthenticated REST API requests are rejected.
- WebSocket connections require a valid temporary authentication token.

## Real-Time Updates

WebSocket clients connect to:

```text
/ws/equipment
```

The frontend first requests a temporary authentication token through the authenticated REST endpoint:

```text
POST /api/websocket-token
```

The token is then used to establish the WebSocket connection.

Tokens:

- Are generated using secure random bytes.
- Expire after 60 seconds.
- Can only be used once.
- Are validated during the WebSocket handshake.

When equipment is added, updated, or deleted, the backend broadcasts an event containing the action and affected equipment.

Other connected browser tabs receive these updates automatically without requiring a page refresh.

## Project Structure

eyerov-equipment-tracker/
|-- backend/
|   |-- src/
|       |-- main/
|           |-- java/com/eyerov/equipmenttracker/
|           |-- resources/
|               |-- application.properties
|               |-- static/
|                   |-- index.html
|-- docker-compose.yml
|-- .gitignore
|-- README.md

## Technologies Used

| Category | Technology |
|---|---|
| Backend | Java, Spring Boot |
| Frontend | HTML, CSS, JavaScript |
| Database | PostgreSQL |
| ORM | Spring Data JPA, Hibernate |
| Authentication | Spring Security, HTTP Basic |
| Password Hashing | BCrypt |
| Real-Time Communication | WebSockets |
| Containerization | Docker, Docker Compose |
| Build Tool | Maven |

## Future Improvements

- Role-based access control.
- Equipment activity history.
- Improved equipment filtering and reporting.
- Automated backend and integration tests.
- Production deployment with HTTPS and secure WebSocket connections.