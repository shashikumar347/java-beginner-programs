# Employee Management API – Spring Boot + JWT Security + REST API Integration

## 1. Project Overview

Employee Management API is a RESTful backend application developed using Java and Spring Boot.

It provides employee CRUD (Create, Read, Update, Delete) operations, user authentication, role-based authorization, and integration with an external REST API.

Employee information is stored in a MySQL database using Spring Data JPA and Hibernate.

The application uses Spring Security and JSON Web Token (JWT) authentication to secure protected endpoints.

Additionally, the application consumes the public JSONPlaceholder REST API using Spring's `RestClient` to retrieve external user information and expose it through its own REST endpoints.

### Key Features

- Employee CRUD operations.
- User registration and login.
- BCrypt password hashing.
- JWT-based authentication.
- Stateless session management.
- Role-based authorization (ADMIN and USER).
- Input validation using Jakarta Bean Validation.
- Global exception handling.
- MySQL database integration.
- External REST API integration using RestClient.
- JSON response mapping using DTOs.
- Connection and read timeout configuration.
- External API exception handling.
- Automated testing using JUnit 5 and Spring Test.
- REST API testing using Postman.

---

## 2. Technologies Used

| Technology | Purpose |
|---|---|
| Java 21 | Programming language and compilation target |
| Spring Boot 4.0.10 | Backend application framework |
| Spring Web MVC | REST API development |
| Spring Security | Authentication and authorization |
| JJWT | JWT generation and validation |
| Spring Data JPA | Database operations |
| Hibernate | ORM framework |
| MySQL 8 | Relational database |
| RestClient | External REST API communication |
| Maven | Dependency management and build |
| JUnit 5 | Automated unit testing |
| Spring Test | Integration testing utilities |
| Postman | API testing |
| Jakarta Bean Validation | Request validation |
| JSONPlaceholder | External sample REST API |

---

## 3. Prerequisites

Install the following software:

- JDK 21 or compatible JDK.
- MySQL Server 8.
- MySQL Workbench (optional).
- Maven.
- Postman.
- Git (optional).

Verify Java and Maven installation:

```bash
java -version
javac -version
mvn -version
```

---

## 4. Project Architecture

The application follows a layered architecture.

```text
                 Client / Postman
                        |
                        v
                Controller Layer
                        |
             -----------------------
             |                     |
             v                     v
        Service Layer        External API Service
             |                     |
             v                     v
       Repository Layer       RestClient
             |                     |
             v                     v
       MySQL Database       JSONPlaceholder API
```

### Main Layers

**Controller Layer**

Handles incoming HTTP requests and returns API responses.

**Service Layer**

Contains business logic and processes application operations.

**Repository Layer**

Communicates with the MySQL database using Spring Data JPA.

**Entity Layer**

Defines database entities such as Employee and User.

**DTO Layer**

Transfers request and response data between the client and application. It also maps external API JSON responses into Java objects.

**Security Layer**

Handles authentication, JWT validation and authorization.

**External API Integration Layer**

Uses Spring RestClient to communicate with JSONPlaceholder, process external responses and handle integration failures.

---

## 5. Database Configuration

Create the database in MySQL:

```sql
CREATE DATABASE employee_management;
```

Configure the database connection in:

`src/main/resources/application.properties`

Example configuration:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/employee_management
spring.datasource.username=root
spring.datasource.password=${DB_PASSWORD}

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

Set the database password as an environment variable before running the application.

Hibernate automatically creates or updates mapped database tables when configured with `ddl-auto=update`.

---

## 6. Environment Variables

The application uses environment variables to protect sensitive configuration.

### Required variables

| Variable | Required | Description |
|---|---|---|
| DB_PASSWORD | Yes | MySQL database password |
| JWT_SECRET | Yes | Base64-encoded JWT signing secret |

The JWT secret must contain at least 32 decoded bytes when using a 256-bit HMAC signing algorithm.

### Generate a JWT secret using PowerShell

```powershell
$bytes = New-Object byte[] 32

$rng = [System.Security.Cryptography.RandomNumberGenerator]::Create()

$rng.GetBytes($bytes)

$env:JWT_SECRET = [Convert]::ToBase64String($bytes)

$rng.Dispose()
```

Set the database password:

```powershell
$env:DB_PASSWORD = "YOUR_MYSQL_PASSWORD"
```

These commands set environment variables for the current PowerShell session.

Alternatively, configure them through your IDE run configuration or operating system environment variables.

### Security Notes

- Never hardcode JWT secrets in source code.
- Never push database passwords to GitHub.
- Never share real access tokens.
- Do not commit application configuration containing actual credentials.

If JWT_SECRET is missing, the application should fail to start with a clear configuration error.

---

## 7. Application Setup

### Step 1: Clone the repository

```bash
git clone YOUR_GITHUB_REPOSITORY_URL
```

### Step 2: Navigate to the project directory

```bash
cd employee-management-api
```

### Step 3: Configure environment variables

Set DB_PASSWORD and JWT_SECRET as explained in Section 6.

### Step 4: Build the application

```bash
mvn clean install
```

### Step 5: Run the application

```bash
mvn spring-boot:run
```

The application runs at:

`http://localhost:8080`

---

## 8. API Endpoints

### Authentication Endpoints

Base URL:

`http://localhost:8080/api/auth`

| Method | Endpoint | Access | Description |
|---|---|---|---|
| POST | /api/auth/register | Public | Register a new user |
| POST | /api/auth/login | Public | Authenticate and generate JWT |

### Employee Endpoints

Base URL:

`http://localhost:8080/api/employees`

| Method | Endpoint | Access | Description |
|---|---|---|---|
| POST | /api/employees | Authenticated | Create employee |
| GET | /api/employees | Authenticated | Get all employees |
| GET | /api/employees/{id} | Authenticated | Get employee by ID |
| PUT | /api/employees/{id} | Authenticated | Update employee |
| DELETE | /api/employees/{id} | Authenticated | Delete employee |
| GET | /api/employees/admin | ADMIN only | Access admin endpoint |

### External API Integration Endpoints

Base URL:

`http://localhost:8080/api/external-users`

| Method | Endpoint | Access | Description |
|---|---|---|---|
| GET | /api/external-users | JWT authenticated | Fetch all external users |
| GET | /api/external-users/{id} | JWT authenticated | Fetch external user by ID |

These endpoints communicate with JSONPlaceholder through the ExternalApiService.

### User Roles

**USER**

- Created through the registration API.
- Can access authenticated employee endpoints.
- Cannot access ADMIN-only endpoints.

**ADMIN**

- Provisioned through the application's initial admin seeding mechanism.
- Can access authenticated employee endpoints.
- Can access ADMIN-only endpoints.

---

## 9. Authentication and Authorization

The application uses JWT-based authentication with Spring Security.

### Authentication

1. The user registers through the registration endpoint.
2. The user logs in using valid credentials.
3. Spring Security authenticates the user.
4. The application generates a JWT access token.
5. The client receives the token.

### Authorization

For protected endpoints, the client must include the JWT token in the Authorization header.

Example:

```http
Authorization: Bearer YOUR_ACCESS_TOKEN
```

The JWT authentication filter validates the token before allowing access to protected resources.

The application uses stateless session management, so authentication is handled using JWT rather than server-side HTTP sessions.

### Role-Based Authorization

- USER can access authenticated employee operations.
- ADMIN can access administrative operations.
- Unauthorized requests are rejected by Spring Security.

---

## 10. External REST API Integration

### Overview

The application integrates with JSONPlaceholder, a public sample REST API.

External API URL:

`https://jsonplaceholder.typicode.com`

JSONPlaceholder provides sample user information in JSON format.

The application consumes this API using Spring's RestClient and exposes the retrieved information through its own REST endpoints.

### External API Details

| Property | Value |
|---|---|
| API Provider | JSONPlaceholder |
| Base URL | https://jsonplaceholder.typicode.com |
| HTTP Method | GET |
| Resource | /users |
| Individual Resource | /users/{id} |
| Authentication | Not required |
| Response Format | JSON |

### External API Endpoints

**Fetch all users**

```http
GET https://jsonplaceholder.typicode.com/users
```

**Fetch a single user**

```http
GET https://jsonplaceholder.typicode.com/users/1
```

### Sample External API Response

```json
{
    "id": 1,
    "name": "Leanne Graham",
    "username": "Bret",
    "email": "Sincere@april.biz",
    "phone": "1-770-736-8031 x56442",
    "website": "hildegard.org"
}
```

### ExternalUserDto

The application uses ExternalUserDto to map the external JSON response into a Java object.

Fields:

- id
- name
- username
- email
- phone
- website

This separates the external API response structure from the application's internal database entities.

### ExternalApiService

ExternalApiService is responsible for communicating with JSONPlaceholder.

Responsibilities:

1. Create and configure RestClient.
2. Send HTTP GET requests.
3. Fetch all external users.
4. Fetch an individual external user by ID.
5. Convert JSON responses into ExternalUserDto objects.
6. Validate required response fields.
7. Handle empty or unexpected responses.
8. Handle HTTP errors, connection failures and timeouts.

The controller communicates with this service instead of directly making external HTTP requests.

### RestClient Configuration

The RestClient uses the following configuration:

| Setting | Value |
|---|---|
| Base URL | https://jsonplaceholder.typicode.com |
| Connection timeout | 5 seconds |
| Read timeout | 10 seconds |

The connection timeout limits how long the application waits to establish a connection with the external server.

The read timeout limits how long the application waits to receive data after establishing the connection.

### External API Request Flow

```text
Postman
   |
   v
ExternalUserController
   |
   v
ExternalApiService
   |
   v
RestClient
   |
   v
JSONPlaceholder API
   |
   v
External JSON Response
   |
   v
ExternalUserDto
   |
   v
Controller Response
   |
   v
Postman
```

The application retrieves external information and returns it to the client without storing those external user records in the employee database.

---

## 11. External API Error Handling

The integration includes exception handling to manage failures during external API communication.

### Exception Handling

**ExternalApiException**

Handles external API failures, unsuccessful HTTP responses and unexpected response conditions.

**ExternalApiTimeoutException**

Handles timeout-related failures when the external service takes too long to respond.

### Error Scenarios

| Scenario | Handling |
|---|---|
| Successful API response | Return mapped DTO data |
| Empty response | Handle as an invalid or unexpected response |
| Missing required fields | Reject unexpected response data |
| External HTTP error | Throw ExternalApiException |
| Connection failure | Handle connection exception |
| Request timeout | Throw ExternalApiTimeoutException |
| Invalid user ID | Return an appropriate client error |

The application provides meaningful error messages rather than exposing internal stack traces, secrets or implementation details to API consumers.

---

## 12. Automated Testing

The application uses JUnit 5 and Spring Test to verify application functionality and external API integration.

### ExternalApiServiceTest

The integration service has automated tests covering successful responses and failure scenarios.

The tests use MockRestServiceServer to simulate external API responses without depending on the actual external service.

This helps verify service behavior in a controlled testing environment.

### EmployeeManagementApiApplicationTests

Tests the Spring Boot application context to verify that the application can initialize successfully.

### Run Automated Tests

Execute:

```bash
mvn clean test
```

Maven performs the following operations:

1. Removes previously compiled files.
2. Compiles application source code.
3. Compiles test classes.
4. Executes automated tests.
5. Displays the test results.

### Latest Test Results

The latest successful Maven test execution produced:

| Test Class | Tests | Failures | Errors |
|---|---:|---:|---:|
| EmployeeManagementApiApplicationTests | 1 | 0 | 0 |
| ExternalApiServiceTest | 5 | 0 | 0 |
| **Total** | **6** | **0** | **0** |

Build Status:

```text
BUILD SUCCESS

Tests run: 6
Failures: 0
Errors: 0
Skipped: 0
```

---

## 13. Postman Testing

Postman is used to verify the application's REST endpoints.

### Existing API Testing

- User registration.
- User login.
- JWT token generation.
- Employee CRUD operations.
- Role-based access control.

### External API Testing

**Test 1: Fetch all external users**

```http
GET http://localhost:8080/api/external-users
```

Add the JWT token in the Authorization header.

**Test 2: Fetch an external user by ID**

```http
GET http://localhost:8080/api/external-users/1
```

**Test 3: Invalid ID format**

```http
GET http://localhost:8080/api/external-users/abc
```

Expected response:

```json
{
    "error": "Invalid ID. Please provide a numeric ID."
}
```

**Test 4: Nonexistent external user**

```http
GET http://localhost:8080/api/external-users/999
```

Verify the application's error-handling behavior.

**Test 5: Authentication verification**

Test the protected integration endpoints:

- With a valid JWT token.
- Without a JWT token.
- With an invalid or expired JWT token.

**Test 6: External service failure**

Verify the application's behavior when the external service is unavailable or a request times out.

---

## 14. Security Considerations

The application follows important security practices:

- Passwords are hashed using BCrypt.
- JWT signing secrets are stored in environment variables.
- Protected endpoints require valid JWT authentication.
- Role-based authorization restricts administrative operations.
- Stateless authentication is used.
- External API errors are handled without exposing internal details.
- Sensitive configuration is excluded from source control.

---

## 15. Future Improvements

Possible enhancements include:

- Add caching for frequently requested external user data.
- Implement retry mechanisms for temporary external API failures.
- Add circuit breaker functionality.
- Add structured logging and monitoring.
- Add more integration and security test cases.
- Improve API documentation using Swagger/OpenAPI.

---

## 16. Conclusion

Employee Management API demonstrates the development of a secure Spring Boot REST application with database integration, JWT authentication, role-based authorization and external REST API communication.

The project combines internal employee management functionality with external data retrieval using Spring RestClient.

It also demonstrates DTO mapping, timeout configuration, exception handling, automated testing and REST API verification using Postman.

The application follows a layered architecture that separates controllers, services, repositories and external API communication, making it easier to maintain and extend.

---

## 17. Repository

**GitHub Repository:**

YOUR_GITHUB_REPOSITORY_URL

**Project:** Employee Management API

**Framework:** Spring Boot

**Database:** MySQL

**External API:** JSONPlaceholder

**Authentication:** Spring Security + JWT
