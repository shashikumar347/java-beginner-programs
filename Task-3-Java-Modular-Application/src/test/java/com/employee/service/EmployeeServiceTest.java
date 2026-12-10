
package com.employee.service;

import com.employee.exception.EmployeeNotFoundException;
import com.employee.exception.InvalidEmployeeDataException;
import com.employee.model.Employee;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class EmployeeServiceTest {

    @Test
    void testAddEmployee() {

        // Arrange
        EmployeeService service = new EmployeeService();

        Employee employee = new Employee(101, "Rahul", 25000);

        // Act
        service.addEmployee(employee);

        // Assert
        assertEquals(1, service.getEmployeeCount());
    }


@Test
void testGetAllEmployees() {

    // Arrange
    EmployeeService service = new EmployeeService();

    Employee emp1 = new Employee(101, "Rahul", 25000);
    Employee emp2 = new Employee(102, "Priya", 30000);

    // Act
    service.addEmployee(emp1);
    service.addEmployee(emp2);

    // Assert
    assertEquals(2, service.getAllEmployees().size());
 }

 @Test
void testGetEmployeeCount() {

    // Arrange
    EmployeeService service = new EmployeeService();

    Employee emp1 = new Employee(101, "Rahul", 25000);
    Employee emp2 = new Employee(102, "Priya", 30000);
    Employee emp3 = new Employee(103, "Kiran", 35000);

    // Act
    service.addEmployee(emp1);
    service.addEmployee(emp2);
    service.addEmployee(emp3);

    // Assert
    assertEquals(3, service.getEmployeeCount());
 }


@Test
void testGetEmployeeById() throws EmployeeNotFoundException {

    // Arrange
    EmployeeService service = new EmployeeService();

    Employee employee = new Employee(101, "Rahul", 25000);

    service.addEmployee(employee);

    // Act
    Employee result = service.getEmployeeById(101);

    // Assert
    assertEquals("Rahul", result.getName());
 }


@Test
void testGetEmployeeByIdNotFound() {

    // Arrange
    EmployeeService service = new EmployeeService();

    // Act and Assert
    assertThrows(
        EmployeeNotFoundException.class,
        () -> service.getEmployeeById(105)
    );
 }

 @Test
void testEmployeeNotFoundExceptionMessage() {

    // Arrange
    EmployeeService service = new EmployeeService();

    // Act
    EmployeeNotFoundException exception = assertThrows(
        EmployeeNotFoundException.class,
        () -> service.getEmployeeById(105)
    );

    // Assert
    assertEquals(
        "Employee with ID 105 not found!",
        exception.getMessage()
    );
 }

 @Test
void testAddNullEmployee() {

    // Arrange
    EmployeeService service = new EmployeeService();

    // Act and Assert
    assertThrows(
        IllegalArgumentException.class,
        () -> service.addEmployee(null)
    );
 }

 // Edge case: search on empty service
 @Test
 void testGetEmployeeByIdOnEmptyService() {

    // Arrange
    EmployeeService service = new EmployeeService();

    // Act and Assert
    assertThrows(
        EmployeeNotFoundException.class,
        () -> service.getEmployeeById(101)
    );
 }

 // Invalid input: duplicate employee ID
 @Test
 void testAddDuplicateEmployeeId() {

    // Arrange
    EmployeeService service = new EmployeeService();

    service.addEmployee(new Employee(101, "Rahul", 25000));

    // Act and Assert
    assertThrows(
        InvalidEmployeeDataException.class,
        () -> service.addEmployee(new Employee(101, "Priya", 30000))
    );
 }

 // Invalid input: null name
 @Test
 void testAddEmployeeWithNullName() {

    // Arrange
    EmployeeService service = new EmployeeService();

    // Act and Assert
    assertThrows(
        InvalidEmployeeDataException.class,
        () -> service.addEmployee(new Employee(104, null, 20000))
    );
 }

 // Invalid input: empty name
 @Test
 void testAddEmployeeWithEmptyName() {

    // Arrange
    EmployeeService service = new EmployeeService();

    // Act and Assert
    assertThrows(
        InvalidEmployeeDataException.class,
        () -> service.addEmployee(new Employee(104, "  ", 20000))
    );
 }

 // Invalid input: negative salary
 @Test
 void testAddEmployeeWithNegativeSalary() {

    // Arrange
    EmployeeService service = new EmployeeService();

    // Act and Assert
    assertThrows(
        InvalidEmployeeDataException.class,
        () -> service.addEmployee(new Employee(104, "Kiran", -5000))
    );
 }

 // Edge case: returned list cannot be modified
 @Test
 void testGetAllEmployeesIsUnmodifiable() {

    // Arrange
    EmployeeService service = new EmployeeService();

    service.addEmployee(new Employee(101, "Rahul", 25000));

    // Act and Assert
    assertThrows(
        UnsupportedOperationException.class,
        () -> service.getAllEmployees().clear()
    );
 }

 // Package-private method works inside the same package
 @Test
 void testClearEmployees() {

    // Arrange
    EmployeeService service = new EmployeeService();

    service.addEmployee(new Employee(101, "Rahul", 25000));

    // Act
    service.clearEmployees();

    // Assert
    assertEquals(0, service.getEmployeeCount());
 }

}
