
class Employee {

    String name;
    int employeeId;
    double salary;

    void displayDetails() {
        System.out.println("Employee Name: " + name);
        System.out.println("Employee ID: " + employeeId);
        System.out.println("Employee Salary: " + salary);
    }
}

// Manager inherits Employee
class Manager extends Employee {

    String department;

    void displayDepartment() {
        System.out.println("Department: " + department);
    }
}

public class Inheritance {

    public static void main(String[] args) {

        // Creating Manager object
        Manager manager = new Manager();

        // Assigning inherited fields
        manager.name = "Rahul";
        manager.employeeId = 101;
        manager.salary = 50000;

        // Assigning Manager's own field
        manager.department = "Development";

        // Calling inherited method
        manager.displayDetails();

        // Calling Manager's own method
        manager.displayDepartment();
    }
}
