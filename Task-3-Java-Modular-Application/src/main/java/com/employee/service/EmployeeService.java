
package com.employee.service;

import com.employee.model.Employee;
import com.employee.exception.EmployeeNotFoundException;
import com.employee.exception.InvalidEmployeeDataException;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class EmployeeService {

    private List<Employee> employees = new ArrayList<>();

   // Add employee
    public void addEmployee(Employee employee) {

        if (employee == null) {
            throw new IllegalArgumentException(
                    "Employee cannot be null!"
            );
        }

        // Validate name (unchecked exception)
        if (employee.getName() == null ||
                employee.getName().trim().isEmpty()) {
            throw new InvalidEmployeeDataException(
                    "Employee name cannot be empty!"
            );
        }

        // Validate salary (unchecked exception)
        if (employee.getSalary() < 0) {
            throw new InvalidEmployeeDataException(
                    "Salary cannot be negative!"
            );
        }

        // Check for duplicate employee ID
        for (Employee emp : employees) {
            if (emp.getId() == employee.getId()) {
                throw new InvalidEmployeeDataException(
                        "Employee with ID " +
                        employee.getId() +
                        " already exists!"
                );
            }
        }

        employees.add(employee);
        System.out.println("Employee added successfully!");
    }

    // Display all employees (read-only list)
    public List<Employee> getAllEmployees() {
        return Collections.unmodifiableList(employees);
    }

    // Display employee count
    public int getEmployeeCount() {
        return employees.size();
    }

    // Find employee by ID
    public Employee getEmployeeById(int id)
            throws EmployeeNotFoundException {

        for (Employee employee : employees) {

            if (employee.getId() == id) {
                return employee;
            }
        }

        throw new EmployeeNotFoundException(
                "Employee with ID " + id + " not found!"
        );
    }

    // Package-private method
    // Accessible only inside com.employee.service package
    void clearEmployees() {
        employees.clear();
    }
}
