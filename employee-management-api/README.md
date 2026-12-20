# Employee Management API – Spring Boot + JWT Security

## 1. Project Overview

Employee Management API is a RESTful web application developed using Java and Spring Boot.

It allows users to perform CRUD (Create, Read, Update, Delete) operations on employee records.

Employee information is stored in a MySQL database using Spring Data JPA and Hibernate.

The application is secured using Spring Security and JSON Web Token (JWT) authentication.

Users must register and log in to receive a JWT access token. This token is required to access protected API endpoints.

Role-based authorization restricts administrative operations to users with the ADMIN role.

### Key Features

- Employee CRUD operations.
- User registration and login.
- BCrypt password encryption (hashing).
- JWT-based authentication.
- Stateless session management.
- Role-based authorization (ADMIN and USER).
- Input validation using Jakarta Bean Validation.
- Global exception handling.
- MySQL database integration.
- REST API testing using Postman.

---

## 2. Technologies Used

| Technology | Purpose |
|---|---|
| Java 21 | Programming language |
| Spring Boot | Backend application framework |
| Spring Security | Application security |
| JJWT | JWT generation and validation |
| Spring Data JPA | Database operations |
| Hibernate | ORM framework |
| MySQL 8 | Relational database |
| Maven | Dependency management and build |
| Postman | API testing |
| Jakarta Bean Validation | Request validation |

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
Employee Management API
        |
        v
Controller Layer
        |
        v
Service Layer
        |
        v
Repository Layer
        |
        v
MySQL Database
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

Transfers request and response data between the client and application.

**Security Layer**

Handles authentication, JWT validation and authorization.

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

**Security Notes:**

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

### Step 3: Build the application

```bash
mvn clean install
```

### Step 4: Run the application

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