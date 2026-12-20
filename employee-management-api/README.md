# Employee Management API

## Project Overview

Employee Management API is a RESTful web application developed using Java and Spring Boot. It allows users to perform CRUD (Create, Read, Update, Delete) operations on employee records.

Employee information is stored in a MySQL database using Spring Data JPA and Hibernate.

The API is secured with Spring Security and JWT. Users must register and log in to receive an access token, which is required for all protected endpoints. Role-based authorization restricts the admin endpoint to ADMIN accounts only.

## Technologies Used

- Java 21
- Spring Boot
- Spring Security
- JWT (JJWT)
- Spring Data JPA
- Hibernate
- MySQL 8
- Maven
- Postman
- Jakarta Bean Validation

## Prerequisites

Install the following software:

- JDK 21 or compatible JDK
- MySQL Server 8
- MySQL Workbench (optional)
- Postman
- Git (optional)

## Database Configuration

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
spring.datasource.password=YOUR_PASSWORD

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

Replace `YOUR_PASSWORD` with your MySQL password.

Hibernate automatically creates the employees table when the application starts, if configured with `ddl-auto=update`.

## Environment Variables

The JWT signing secret is read from an environment variable. It must be set before starting the application. Never commit the secret to GitHub.

Set it in PowerShell before running the app:

```powershell
$bytes = New-Object byte[] 32
[System.Security.Cryptography.RNGCryptoServiceProvider]::Create().GetBytes($bytes)
$env:JWT_SECRET = [Convert]::ToBase64String($bytes)
```

Or set `JWT_SECRET` through your IDE run configuration or operating system environment variables.

Optional environment variables:

| Variable | Required | Description |
|---|---|---|
| JWT_SECRET | Yes | Base64-encoded JWT signing secret (at least 32 bytes decoded) |

If the variable is missing, the application fails to start with a clear error.

## Application Setup

Clone the repository:

```bash
git clone YOUR_GITHUB_REPOSITORY_URL
```

Navigate into the project:

```bash
cd employee-management-api
```

Build the application:

```bash
.\mvnw.cmd clean install
```

Run the application:

```bash
.\mvnw.cmd spring-boot:run
```

The application runs at:

`http://localhost:8080`

## API Endpoints

Employee base URL:

`http://localhost:8080/api/employees`

Auth base URL:

`http://localhost:8080/api/auth`

| Method | Endpoint | Access | Description |
|---|---|---|---|
| POST | /api/auth/register | Public | Register a new user (role USER) |
| POST | /api/auth/login | Public | Log in and receive a JWT token |
| POST | /api/employees | Authenticated | Create employee |
| GET | /api/employees | Authenticated | Get all employees |
| GET | /api/employees/{id} | Authenticated | Get employee by ID |
| PUT | /api/employees/{id} | Authenticated | Update employee |
| DELETE | /api/employees/{id} | Authenticated | Delete employee |
| GET | /api/employees/admin | ADMIN only | Admin-only endpoint |

Roles:

- `USER` - created by registration; can access all authenticated employee endpoints.
- `ADMIN` - seeded automatically on first startup as username `admin`; required for `/api/employees/admin`.

## Authentication and Authorization

1. Register a user with `POST /api/auth/register`.
2. Log in with `POST /api/auth/login` to receive a JWT access token.
3. Send the token on protected requests using the header:

```http
Authorization: Bearer <your-token>
```

Missing, invalid, or expired tokens return `401 Unauthorized`. Authenticated users without the required role return `403 Forbidden`.

## Sample Auth Requests and Responses

### 1. Register

**POST** `/api/auth/register`

Request:

```json
{
  "username": "john",
  "email": "john@example.com",
  "password": "Password123"
}
```

Expected response: `201 Created`

```text
User registered successfully
```

The password is stored as a BCrypt hash, never in plain text.

### 2. Register with invalid fields

**POST** `/api/auth/register`

Request:

```json
{
  "username": "",
  "email": "not-an-email",
  "password": "123"
}
```

Expected response: `400 Bad Request`

```json
{
  "username": "Username is required",
  "email": "Please provide a valid email address",
  "password": "Password must contain at least 8 characters"
}
```

### 3. Login

**POST** `/api/auth/login`

Request:

```json
{
  "username": "john",
  "password": "Password123"
}
```

Expected response: `200 OK`

```text
<your-jwt-token>
```

### 4. Login with wrong password

**POST** `/api/auth/login`

Request:

```json
{
  "username": "john",
  "password": "WrongPassword1"
}
```

Expected response: `401 Unauthorized`

```json
{
  "error": "Invalid username or password"
}
```

### 5. Call protected endpoint without token

**GET** `/api/employees`

Expected response: `401 Unauthorized`

### 6. Call protected endpoint with valid token

**GET** `/api/employees`

Header:

```http
Authorization: Bearer <your-jwt-token>
```

Expected response: `200 OK`

### 7. Admin-only endpoint

**GET** `/api/employees/admin`

- With a `USER` token: `403 Forbidden`
- With the `admin` account token: `200 OK`

```text
Welcome Admin! Access granted.
```

## Sample API Requests and Responses

### 1. Create Employee

**POST** `/api/employees`

Request:

```json
{
  "name": "Rahul",
  "email": "rahul@gmail.com",
  "department": "IT",
  "salary": 35000
}
```

Expected response: `201 Created`

```json
{
  "id": 1,
  "name": "Rahul",
  "email": "rahul@gmail.com",
  "department": "IT",
  "salary": 35000.0
}
```

### 2. Get All Employees

**GET** `/api/employees`

Expected response: `200 OK`

```json
[
  {
    "id": 1,
    "name": "Rahul",
    "email": "rahul@gmail.com",
    "department": "IT",
    "salary": 35000.0
  }
]
```

### 3. Get Employee By ID

**GET** `/api/employees/1`

Expected response: `200 OK`

```json
{
  "id": 1,
  "name": "Rahul",
  "email": "rahul@gmail.com",
  "department": "IT",
  "salary": 35000.0
}
```

### 4. Update Employee

**PUT** `/api/employees/1`

Request:

```json
{
  "name": "Rahul",
  "email": "rahul@gmail.com",
  "department": "Development",
  "salary": 45000
}
```

Expected response: `200 OK`

### 5. Delete Employee

**DELETE** `/api/employees/1`

Expected response: `204 No Content`

## Testing

API endpoints are tested using Postman.

### Postman Security Test Checklist

Run these tests in order:

1. Register a new user - expect `201`.
2. Register with missing or invalid fields - expect `400` with validation messages.
3. Log in with correct credentials - expect `200` and a JWT token.
4. Log in with an incorrect password - expect `401`.
5. Call `GET /api/employees` without a token - expect `401`.
6. Call `GET /api/employees` with a valid `Bearer` token - expect `200`.
7. Call `GET /api/employees` with an invalid or expired token - expect `401`.
8. Call `GET /api/employees/admin` with a `USER` token - expect `403`.
9. Call `GET /api/employees/admin` with the `admin` token - expect `200`.

Employee CRUD requests also require the `Authorization: Bearer <token>` header.

### Successful Test Cases

- Create an employee successfully.
- Retrieve all employees.
- Retrieve an employee using an existing ID.
- Update employee details.
- Delete an existing employee.

### Invalid Input Test Case

Send a POST request with invalid employee details:

```json
{
  "name": "",
  "email": "invalid-email",
  "department": "",
  "salary": -100
}
```

Expected response: `400 Bad Request`, with validation error messages for invalid fields.

### Not Found Test Cases

Test the following requests using a nonexistent employee ID:

- GET `/api/employees/999`
- PUT `/api/employees/999`
- DELETE `/api/employees/999`

Expected response: `404 Not Found`.

Example error response:

```json
{
  "error": "Employee not found with ID: 999"
}
```

## Database Verification

Execute the following SQL queries:

```sql
USE employee_management;

SHOW TABLES;

SELECT * FROM employees;

SELECT id, username, email, role FROM users;
```

The `users` table stores BCrypt-hashed passwords. Verify that the `password` column contains a hash starting with `$2a$` or `$2b$`, not plain text.

## Build and Test

Run the following command to build the project and execute automated tests:

```bash
.\mvnw.cmd clean install
```

The build should finish with `BUILD SUCCESS`.

## Author

Employee Management API - Java Spring Boot Learning Project.