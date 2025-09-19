CRM Demo
This is a Spring Boot-based CRM (Customer Relationship Management) application for managing clients, contacts, tasks, and user authentication. The application uses PostgreSQL for data persistence, Redis for caching, and JWT for authentication.
Prerequisites

Java 11: Ensure Java 11 is installed (java -version to verify).
Maven: Required for building and running the project (mvn --version to verify).
PostgreSQL: A running PostgreSQL instance (e.g., on localhost:5432) with a database named postgres.
Redis: A running Redis instance (e.g., on localhost:6379).
Git: For cloning the repository (optional).

Setup Instructions

Clone the Repository (if applicable):
git clone <repository-url>
cd crm_demo


Install PostgreSQL:

Ensure PostgreSQL is running on localhost:5432.
Create a database named postgres:psql -U postgres -c "CREATE DATABASE postgres;"


Verify credentials: username=postgres, password=1 (update application.properties if different).


Install Redis:

Install Redis (e.g., sudo apt-get install redis-server on Ubuntu).
Start Redis:redis-server


Verify Redis is running on localhost:6379.


Configure Application:

Update src/main/resources/application.properties with the following:spring.application.name=crm_demo
spring.datasource.url=jdbc:postgresql://localhost:5432/postgres
spring.datasource.username=postgres
spring.datasource.password=1
spring.jpa.database-platform=org.hibernate.dialect.PostgreSQLDialect
spring.jpa.hibernate.ddl-auto=create-only
spring.redis.host=localhost
spring.redis.port=6379
secret=crm.demo.secret.key




Build the Project:
mvn clean install


Run the Application:

Using Maven:mvn spring-boot:run


Or, build and run the JAR:mvn clean package
java -jar target/crm_demo-0.0.1-SNAPSHOT.jar




Verify:

The application runs on http://localhost:8080 by default.
Check logs for errors related to database or Redis connections.
Test APIs using tools like Postman or curl.



REST API Endpoints
The application exposes RESTful endpoints for managing clients, contacts, tasks, and authentication. All endpoints are prefixed with /api except for authentication endpoints, which use /auth.
Authentication (/auth)

POST /auth/authorise

Description: Authenticates a user and generates a JWT token.
Input: JSON body with email and password (e.g., {"email": "user@example.com", "password": "pass"}).
Output: JSON with JWT token (e.g., {"token": "<jwt-token>"}).
Status Codes: 200 (OK), 401 (Unauthorized).


GET /auth/me

Description: Retrieves the authenticated user's details using the JWT token.
Input: Authorization header with Bearer <jwt-token>.
Output: JSON ContactDTO with user details (e.g., {"id": 1, "email": "user@example.com", ...}).
Status Codes: 200 (OK), 401 (Unauthorized).



Clients (/api)

GET /api/client/{id}

Description: Retrieves a client by ID.
Input: Path variable id (e.g., /api/client/1).
Output: JSON ClientDTO (e.g., {"id": 1, "companyName": "Acme Corp", ...}).
Status Codes: 200 (OK), 404 (Not Found).


GET /api/clients

Description: Retrieves all clients.
Input: None.
Output: JSON array of ClientDTO objects.
Status Codes: 200 (OK), 204 (No Content).


POST /api/client

Description: Creates a new client.
Input: JSON ClientDTO (e.g., {"companyName": "Acme Corp", "address": "123 Main St", "industryName": "Tech"}).
Output: JSON ClientDTO of the created client.
Status Codes: 201 (Created), 204 (No Content).


PUT /api/client

Description: Updates an existing client.
Input: JSON ClientDTO with updated fields and id.
Output: JSON ClientDTO of the updated client.
Status Codes: 200 (OK), 204 (No Content).



Contacts (/api)

GET /api/contact/{id}

Description: Retrieves a contact by ID.
Input: Path variable id (e.g., /api/contact/1).
Output: JSON ContactDTO (e.g., {"id": 1, "firstName": "John", "lastName": "Doe", ...}).
Status Codes: 200 (OK), 404 (Not Found).


GET /api/contacts?clientId={clientId}

Description: Retrieves contacts associated with a client ID.
Input: Query parameter clientId (e.g., /api/contacts?clientId=1).
Output: JSON array of ContactDTO objects.
Status Codes: 200 (OK), 404 (Not Found).


POST /api/contact

Description: Creates a new contact.
Input: JSON ContactDTO (e.g., {"firstName": "John", "lastName": "Doe", "email": "john@example.com", ...}).
Output: JSON ContactDTO of the created contact.
Status Codes: 201 (Created), 204 (No Content).


PUT /api/contact

Description: Updates an existing contact.
Input: JSON ContactDTO with updated fields and id.
Output: JSON ContactDTO of the updated contact.
Status Codes: 200 (OK), 204 (No Content).



Tasks (/api)

GET /api/task/{id}

Description: Retrieves a task by ID.
Input: Path variable id (e.g., /api/task/1).
Output: JSON TaskDTO (e.g., {"id": 1, "description": "Follow up", ...}).
Status Codes: 200 (OK), 404 (Not Found).


GET /api/tasks?contactId={contactId}

Description: Retrieves tasks associated with a contact ID (or all tasks if contactId=0).
Input: Optional query parameter contactId (e.g., /api/tasks?contactId=1).
Output: JSON array of TaskDTO objects.
Status Codes: 200 (OK), 404 (Not Found).


POST /api/task

Description: Creates a new task.
Input: JSON TaskDTO (e.g., {"description": "Follow up", "status": "OPEN", ...}).
Output: JSON TaskDTO of the created task.
Status Codes: 201 (Created), 204 (No Content).


PUT /api/task

Description: Updates an existing task.
Input: JSON TaskDTO with updated fields and id.
Output: JSON TaskDTO of the updated task.
Status Codes: 200 (OK), 204 (No Content).



Troubleshooting

Port Conflict: If port 8080 is in use, add server.port=8081 to application.properties or pass --server.port=8081 when running.
Database Issues: Ensure PostgreSQL is running and the postgres database exists with correct credentials.
Redis Issues: Verify Redis is running on localhost:6379 (redis-server to start).
JWT Issues: Ensure the secret property is correctly set for token signing.
Build Errors: Run mvn clean install to resolve dependency issues.

License
This project is licensed under the MIT License.