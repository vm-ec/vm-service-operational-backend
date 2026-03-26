## Project Description

VM Service Operational Backend is a Spring Boot REST API that serves as the backend for an operational dashboard used to monitor and manage insurance microservices. It tracks internal services (Policy, Billing, Claims, Product & Filings, Shared Services), their associated applications with production and sandbox health-check URLs, and external integrations (Teams apps, health monitors). It also includes a health proxy endpoint that pings any given URL and reports its live status.

---

## Features

- Full CRUD operations for **Services**, **Applications**, and **External Services**
- **Health Proxy** — pings any URL and returns `UP`/`DOWN` status with HTTP code and response time
- **Dashboard Config** endpoint — returns a single aggregated payload of all services, applications, and external services
- **Bulk create** support for services and applications
- **Default data initialization** on startup via `DataInitializer` (50 applications across 5 service categories)
- In-memory H2 database with browser console enabled
- CORS configured for local frontend development (`localhost:3000`, `localhost:5173`)
- Docker support with multi-stage build

---

## Tech Stack

| Layer | Technology |
|---|---|
| Language | Java 17 |
| Framework | Spring Boot 4.0.3 |
| Persistence | Spring Data JPA + Hibernate |
| Database | H2 (in-memory) |
| Build Tool | Maven (with Maven Wrapper) |
| Utilities | Lombok |
| Containerization | Docker (multi-stage, eclipse-temurin:17-jre) |

---

## Project Structure

```
vm-service-operational-backend/
├── src/main/java/vm/backend_admin/
│   ├── config/
│   │   ├── CorsConfig.java           # Global CORS filter for /api/** routes
│   │   └── DataInitializer.java      # Seeds DB with default services & applications on startup
│   ├── controller/
│   │   ├── ApplicationController.java      # REST endpoints for Applications
│   │   ├── DashboardConfigController.java  # Aggregated dashboard config endpoint
│   │   ├── ExternalServiceController.java  # REST endpoints for External Services
│   │   ├── HealthProxyController.java      # Proxies health checks to external URLs
│   │   └── ServiceController.java          # REST endpoints for Services
│   ├── entity/
│   │   ├── Application.java          # Application entity (linked to a Service)
│   │   ├── ExternalService.java      # External integration entity
│   │   └── Service.java              # Service entity (parent of Applications)
│   ├── repository/
│   │   ├── ApplicationRepository.java
│   │   ├── ExternalServiceRepository.java
│   │   └── ServiceRepository.java
│   ├── service/
│   │   ├── impl/                     # Service layer implementations
│   │   └── *.java                    # Service interfaces
│   └── BackendAdminApplication.java  # Spring Boot entry point
├── src/main/resources/
│   └── application.properties        # DB, JPA, server, and logging config
├── Dockerfile                        # Multi-stage Docker build
├── pom.xml                           # Maven dependencies
└── mvnw / mvnw.cmd                   # Maven wrapper scripts
```

---

## Prerequisites

- **Java 17** or higher
- **Maven 3.8+** (or use the included `mvnw` wrapper — no install needed)
- **Docker** (optional, for containerized deployment)

---

## Installation Steps

1. **Clone the repository**
   ```bash
   git clone <repository-url>
   cd vm-operational-backend/vm-service-operational-backend
   ```

2. **Build the project**
   ```bash
   ./mvnw clean install -DskipTests
   ```
   On Windows:
   ```cmd
   mvnw.cmd clean install -DskipTests
   ```

---

## How to Run the Project

### Run locally with Maven

```bash
./mvnw spring-boot:run
```

On Windows:
```cmd
mvnw.cmd spring-boot:run
```

The server starts at: `http://localhost:8080`

### Run with Docker

```bash
# Build the image
docker build -t vm-operational-backend .

# Run the container
docker run -p 8080:8080 vm-operational-backend
```

### Access H2 Console

Navigate to `http://localhost:8080/h2-console` and use:

| Field | Value |
|---|---|
| JDBC URL | `jdbc:h2:mem:tilesdb` |
| Username | `sa` |
| Password | *(leave blank)* |

> On startup, `DataInitializer` automatically seeds 5 services, 50 applications, and 4 external services into the in-memory database.

---

## API Endpoints

### Services — `/api/services`

| Method | Endpoint | Description |
|---|---|---|
| GET | `/api/services` | Get all services |
| GET | `/api/services/{id}` | Get service by ID |
| GET | `/api/services/category/{category}` | Get services by category |
| POST | `/api/services` | Create a service |
| POST | `/api/services/bulk` | Bulk create services |
| POST | `/api/services/init-default` | Re-initialize default services |
| PUT | `/api/services/{id}` | Update a service |
| DELETE | `/api/services/{id}` | Delete a service |

### Applications — `/api/applications`

| Method | Endpoint | Description |
|---|---|---|
| GET | `/api/applications` | Get all applications |
| GET | `/api/applications/{id}` | Get application by ID |
| GET | `/api/applications/service/{serviceId}` | Get applications by service ID |
| POST | `/api/applications` | Create an application |
| POST | `/api/applications/bulk` | Bulk create applications |
| PUT | `/api/applications/{id}` | Update an application |
| DELETE | `/api/applications/{id}` | Delete an application |

### External Services — `/api/external-services`

| Method | Endpoint | Description |
|---|---|---|
| GET | `/api/external-services` | Get all external services |
| GET | `/api/external-services/{id}` | Get external service by ID |
| POST | `/api/external-services` | Create an external service |
| POST | `/api/external-services/bulk` | Bulk create external services |
| PUT | `/api/external-services/{id}` | Update an external service |
| DELETE | `/api/external-services/{id}` | Delete an external service |

### Dashboard Config — `/api/dashboard-config`

| Method | Endpoint | Description |
|---|---|---|
| GET | `/api/dashboard-config/full` | Get all services, applications, and external services in one response |
| POST | `/api/dashboard-config/init-from-file` | Returns current DB counts as initialization summary |

### Health Proxy — `/api/health-proxy`

| Method | Endpoint | Description |
|---|---|---|
| GET | `/api/health-proxy?url={targetUrl}` | Pings the given URL and returns status, HTTP code, and response time |

**Example response:**
```json
{
  "status": "UP",
  "httpCode": 200,
  "responseTime": 342
}
```

---

## Configuration

All configuration is in `src/main/resources/application.properties`:

| Property | Value | Description |
|---|---|---|
| `server.port` | `8080` | Application port |
| `spring.datasource.url` | `jdbc:h2:mem:tilesdb` | In-memory H2 database |
| `spring.datasource.username` | `sa` | DB username |
| `spring.datasource.password` | *(empty)* | DB password |
| `spring.jpa.hibernate.ddl-auto` | `update` | Auto-creates/updates schema |
| `spring.h2.console.enabled` | `true` | Enables H2 browser console |
| `spring.h2.console.path` | `/h2-console` | H2 console path |
| `spring.jpa.show-sql` | `true` | Logs SQL queries to console |

### CORS

CORS is globally configured in `CorsConfig.java` to allow all methods and headers from any `http://localhost:*` origin.

### Docker / Render Deployment

The `Dockerfile` reads `$PORT` from the environment (provided by platforms like Render). The default fallback is `8080`.

To override the port at runtime:
```bash
docker run -e PORT=9090 -p 9090:9090 vm-operational-backend
```

---
## Screenshots / UI Description

This project is a **backend-only REST API** — there is no frontend UI included. It is designed to be consumed by a frontend dashboard (e.g., React running on `localhost:3000` or `localhost:5173`) that visualizes service health, application statuses, and external integrations.

---
## Future Enhancements

- Swap H2 for a persistent database (PostgreSQL / MySQL) for production use
- Add Spring Security with JWT-based authentication
- Introduce pagination and filtering on list endpoints
- Add WebSocket or SSE support for real-time health status updates
- Integrate with an actual service registry (e.g., Eureka, Consul)
- Add OpenAPI / Swagger UI documentation
- Expand test coverage with unit and integration tests
