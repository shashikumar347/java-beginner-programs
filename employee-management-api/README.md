# Employee Management API

## Project Overview

Employee Management API is a RESTful web application developed using Java and Spring Boot. It allows users to perform CRUD (Create, Read, Update, Delete) operations on employee records.

Employee information is stored in a MySQL database using Spring Data JPA and Hibernate.

## Technologies Used

- Java 21
- Spring Boot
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

Base URL:

`http://localhost:8080/api/employees`

| Method | Endpoint | Description |
|---|---|---|
| POST | /api/employees | Create employee |
| GET | /api/employees | Get all employees |
| GET | /api/employees/{id} | Get employee by ID |
| PUT | /api/employees/{id} | Update employee |
| DELETE | /api/employees/{id} | Delete employee |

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
```

## Build and Test

Run the following command to build the project and execute automated tests:

```bash
.\mvnw.cmd clean install
```

The build should finish with `BUILD SUCCESS`.

## Author

Employee Management API - Java Spring Boot Learning Project.