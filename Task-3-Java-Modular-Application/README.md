# Employee Management System

## Project Description

A simple Employee Management System developed using Java and Maven.

This project demonstrates Java packages, classes, objects, access modifiers, exception handling, and unit testing using JUnit 5.

## Technologies Used

- Java 17
- Maven
- JUnit 5
- VS Code

## Project Structure

```text
src/
├── main/
│   └── java/
│       └── com/employee/
│           ├── app/
│           │   └── Main.java
│           ├── model/
│           │   └── Employee.java
│           ├── service/
│           │   └── EmployeeService.java
│           └── exception/
│               ├── EmployeeNotFoundException.java
│               └── InvalidEmployeeDataException.java
└── test/
    └── java/
        └── com/employee/service/
            └── EmployeeServiceTest.java
```

## Features

- Add employees.
- Display all employees.
- Count total employees.
- Search employees by ID.
- Handle employee-not-found exceptions.
- Validate employee data (name, salary, duplicate ID).
- Execute JUnit unit tests.

## Packages and Access Control

| Package | Responsibility |
|---|---|
| `com.employee.app` | Entry point (`Main`) |
| `com.employee.model` | Data class (`Employee`) |
| `com.employee.service` | Business logic (`EmployeeService`) |
| `com.employee.exception` | Custom exceptions |

Access control examples:

- `Employee` fields are `private` and accessed through `public` getters (encapsulation).
- `EmployeeService.clearEmployees()` is **package-private** (no modifier), so it is
  only accessible inside `com.employee.service` — which is why the test class can
  call it (same package) but `Main` in `com.employee.app` cannot.
- `getAllEmployees()` returns an unmodifiable list, so other packages cannot
  change the internal list.

## Exception Handling

The application demonstrates:

- try-catch-finally
- throws keyword
- Custom checked exception: `EmployeeNotFoundException` (extends `Exception`)
- Custom unchecked exception: `InvalidEmployeeDataException` (extends `RuntimeException`)
- Built-in unchecked exception: `IllegalArgumentException` (null employee)

### Checked vs Unchecked

| Type | Exception | When |
|---|---|---|
| Checked | `EmployeeNotFoundException` | Employee ID not found (must be caught or declared) |
| Unchecked | `InvalidEmployeeDataException` | Empty name, negative salary, duplicate ID |
| Unchecked | `IllegalArgumentException` | Null employee passed to `addEmployee` |

## Debugging

- Set breakpoints in VS Code by clicking left of the line number, then press `F5`.
- When an exception is thrown, the stack trace shows the exact path:
  `Main` → `EmployeeService.getEmployeeById` → `EmployeeNotFoundException`.
- Read stack traces from top to bottom: the first line shows the exception type
  and message, the following lines show where it was thrown.

## How to Run

### 1. Compile the project

```bash
mvn clean compile
```

### 2. Run the application

```bash
java -cp target/classes com.employee.app.Main
```

## How to Run Tests

Execute:

```bash
mvn test
```

To perform a clean test build:

```bash
mvn clean test
```

## Test Cases

The application includes JUnit tests for:

1. Adding an employee.
2. Retrieving all employees.
3. Counting employees.
4. Finding an employee by ID.
5. Handling an employee ID that does not exist.
6. Checking the not-found exception message.
7. Adding a null employee (invalid input).
8. Searching on an empty service (edge case).
9. Adding a duplicate employee ID (invalid input).
10. Adding an employee with null name (invalid input).
11. Adding an employee with empty name (invalid input).
12. Adding an employee with negative salary (invalid input).
13. Ensuring the returned employee list cannot be modified (edge case).
14. Clearing employees using a package-private method.

## Author

Java Learning Project – Employee Management System
