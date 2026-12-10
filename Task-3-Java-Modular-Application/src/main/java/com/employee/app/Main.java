
package com.employee.app;

import com.employee.model.Employee;
import com.employee.service.EmployeeService;
import com.employee.exception.EmployeeNotFoundException;

public class Main {

    public static void main(String[] args) {

        EmployeeService service = new EmployeeService();

        // Create employees
        Employee emp1 = new Employee(101, "Rahul", 25000);
        Employee emp2 = new Employee(102, "Priya", 30000);

        // Add employees
        service.addEmployee(emp1);
        service.addEmployee(emp2);

        // Display employee count
        System.out.println("Total Employees: " +
                service.getEmployeeCount());

        // Find employee using ID (success path)
        try {

            Employee employee = service.getEmployeeById(101);

            System.out.println("Employee Found: " +
                    employee.getName());

        } catch (EmployeeNotFoundException e) {

            System.out.println("Error: " + e.getMessage());

        } finally {

            System.out.println("Employee search completed.");

        }

        // Find missing employee (exception path)
        try {

            Employee employee = service.getEmployeeById(999);

            System.out.println("Employee Found: " +
                    employee.getName());

        } catch (EmployeeNotFoundException e) {

            System.out.println("Error: " + e.getMessage());

            // Print stack trace for debugging
            e.printStackTrace();

        } finally {

            System.out.println("Missing employee search completed.");

        }
    }
}
