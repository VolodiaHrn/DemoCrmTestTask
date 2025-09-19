# CRM Demo

![Java](https://img.shields.io/badge/Java-11-ED8B00.svg?style=flat-square&logo=java&logoColor=white)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-2.x-6DB33F.svg?style=flat-square&logo=spring-boot&logoColor=white)
![PostgreSQL](https://img.shields.io/badge/PostgreSQL-15-316192.svg?style=flat-square&logo=postgresql&logoColor=white)
![Redis](https://img.shields.io/badge/Redis-6.x-DC382D.svg?style=flat-square&logo=redis&logoColor=white)

A Spring Boot-based **Customer Relationship Management (CRM)** application for managing clients, contacts, tasks, and user authentication. The application leverages **PostgreSQL** for data persistence, **Redis** for caching, and **JWT** for secure authentication.

---

## 📋 Prerequisites

To run this project, ensure you have the following installed:

- **Java 11**: Verify with `java -version`.
- **Maven**: Verify with `mvn --version`.
- **PostgreSQL**: A running instance (e.g., on `localhost:5432`) with a database named `postgres`.
- **Redis**: A running instance (e.g., on `localhost:6379`).
- **Git**: Optional, for cloning the repository.

---

## 🛠️ Setup Instructions

Follow these steps to set up and run the project:

1. **Clone the Repository** (if applicable):
   ```bash
   git clone <repository-url>
   cd crm_demo
   ```

2. **Set Up PostgreSQL**:
   - Ensure PostgreSQL is running on `localhost:5432`.
   - Create a database named `postgres`:
     ```bash
     psql -U postgres -c "CREATE DATABASE postgres;"
     ```
   - Verify credentials: `username=postgres`, `password=1`. Update `application.properties` if different.
  
    OR
  - Enter credentials to your own postgres database. All Tables should be generated automatically.


4. **Set Up Redis**:
   - Install Redis (e.g., `sudo apt-get install redis-server` on Ubuntu).
   - Start Redis:
     ```bash
     redis-server
     ```
   - Confirm Redis is running on `localhost:6379`.
  
   OR
   
   - Enter credentials to your own redis server

6. **Configure Application**:
   - Create or update `src/main/resources/application.properties`:
     ```properties
     #SET your port here
     server.port=8080
     spring.application.name=crm_demo
     
     #DB
     #Enter your own credentials for potgre database
     spring.datasource.url=jdbc:postgresql://localhost:5432/postgres 
     spring.datasource.username=postgres
     spring.datasource.password=1
     spring.jpa.database-platform=org.hibernate.dialect.PostgreSQLDialect
     spring.jpa.hibernate.ddl-auto=create-only

     #REDIS
     #Enter your own credentials for redis server
     spring.redis.host=localhost
     spring.redis.port=6379
     secret=crm.demo.secret.key
     ```

7. **Build the Project**:
   ```bash
   mvn clean install
   ```

8. **Run the Application**:
   - Using Maven:
     ```bash
     mvn spring-boot:run
     ```
   - Or, build and run the JAR:
     ```bash
     mvn clean package
     java -jar target/crm_demo-0.0.1-SNAPSHOT.jar
     ```

9. **Verify the Application**:
   - The application runs on `http://localhost:8080` by default. You clould change your port manually. Then it will be `http://localhost:{your_setted_port}`
   - Check console logs for errors related to database or Redis connections.
   - Test APIs using tools like **Postman** or `curl`.

---

## 🚀 REST API Endpoints

The application provides RESTful endpoints for managing clients, contacts, tasks, and authentication. All endpoints (except authentication) are prefixed with `/api`. Below is a summary of the available endpoints.

### 🔐 Authentication (`/auth`)
### THIS part was created for demonstration of auth logic. Further token usage unnecessary.

| Endpoint            | Method | Description                              | Input                                      | Output                                | Status Codes         |
|---------------------|--------|------------------------------------------|--------------------------------------------|---------------------------------------|----------------------|
| `/auth/authorise`   | POST   | Authenticates a user and generates a JWT token. | JSON: `{"email": "user@example.com", "password": "pass"}` | JSON: `{"token": "<jwt-token>"}` | 200 (OK), 401 (Unauthorized) |
| `/auth/me`          | GET    | Retrieves authenticated user details.     | Header: `Authorization: Bearer <jwt-token>` | JSON: `ContactDTO` (e.g., `{"id": 1, "email": "user@example.com", ...}`) | 200 (OK), 401 (Unauthorized) |

### 🏢 Clients (`/api`)

| Endpoint            | Method | Description                              | Input                                      | Output                                | Status Codes         |
|---------------------|--------|------------------------------------------|--------------------------------------------|---------------------------------------|----------------------|
| `/api/client/{id}`  | GET    | Retrieves a client by ID.                | Path: `id` (e.g., `/api/client/1`)         | JSON: `ClientDTO` (e.g., `{"id": 1, "companyName": "Acme Corp", ...}`) | 200 (OK), 404 (Not Found) |
| `/api/clients`      | GET    | Retrieves all clients.                   | None                                       | JSON: Array of `ClientDTO`            | 200 (OK), 204 (No Content) |
| `/api/client`       | POST   | Creates a new client.                    | JSON: `ClientDTO` (e.g., `{"companyName": "Acme Corp", "address": "123 Main St", "industryName": "Tech"}`) | JSON: `ClientDTO` | 201 (Created), 204 (No Content) |
| `/api/client`       | PUT    | Updates an existing client.              | JSON: `ClientDTO` with `id`                | JSON: `ClientDTO`                    | 200 (OK), 204 (No Content) |

### 👤 Contacts (`/api`)

| Endpoint            | Method | Description                              | Input                                      | Output                                | Status Codes         |
|---------------------|--------|------------------------------------------|--------------------------------------------|---------------------------------------|----------------------|
| `/api/contact/{id}` | GET    | Retrieves a contact by ID.               | Path: `id` (e.g., `/api/contact/1`)        | JSON: `ContactDTO` (e.g., `{"id": 1, "firstName": "John", ...}`) | 200 (OK), 404 (Not Found) |
| `/api/contacts`     | GET    | Retrieves contacts for a client.         | Query: `clientId` (e.g., `/api/contacts?clientId=1`) | JSON: Array of `ContactDTO` | 200 (OK), 404 (Not Found) |
| `/api/contact`      | POST   | Creates a new contact.                   | JSON: `ContactDTO` (e.g., `{"firstName": "John", "lastName": "Doe", "email": "john@example.com", ...}`) | JSON: `ContactDTO` | 201 (Created), 204 (No Content) |
| `/api/contact`      | PUT    | Updates an existing contact.             | JSON: `ContactDTO` with `id`                | JSON: `ContactDTO`                    | 200 (OK), 204 (No Content) |

### 📋 Tasks (`/api`)

| Endpoint            | Method | Description                              | Input                                      | Output                                | Status Codes         |
|---------------------|--------|------------------------------------------|--------------------------------------------|---------------------------------------|----------------------|
| `/api/task/{id}`    | GET    | Retrieves a task by ID.                  | Path: `id` (e.g., `/api/task/1`)           | JSON: `TaskDTO` (e.g., `{"id": 1, "description": "Follow up", ...}`) | 200 (OK), 404 (Not Found) |
| `/api/tasks`        | GET    | Retrieves tasks for a contact or all tasks. | Query: `contactId` (optional, e.g., `/api/tasks?contactId=1`) | JSON: Array of `TaskDTO` | 200 (OK), 404 (Not Found) |
| `/api/task`         | POST   | Creates a new task.                      | JSON: `TaskDTO` (e.g., `{"description": "Follow up", "status": "OPEN", ...}`) | JSON: `TaskDTO` | 201 (Created), 204 (No Content) |
| `/api/task`         | PUT    | Updates an existing task.                | JSON: `TaskDTO` with `id`                  | JSON: `TaskDTO`                      | 200 (OK), 204 (No Content) |

---

## 🛠️ Troubleshooting

- **Port Conflict**: If `8080` is in use, add `server.port=8081` to `application.properties` or pass `--server.port=8081` when running.
- **Database Issues**: Ensure PostgreSQL is running and the `postgres` database exists with credentials `username=postgres`, `password=1`.
- **Redis Issues**: Verify Redis is running on `localhost:6379` (`redis-server` to start).
- **JWT Issues**: Ensure the `secret` property is correctly set in `application.properties`.
- **Build Errors**: Run `mvn clean install` to resolve dependency issues.
