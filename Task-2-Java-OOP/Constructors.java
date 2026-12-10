
class Employee {

    String name;
    int employeeId;
    double salary;

    // Default constructor
    Employee() {
        name = "Not Assigned";
        employeeId = 0;
        salary = 0;
    }

    // Parameterized constructor
    Employee(String name, int employeeId, double salary) {
        this.name = name;
        this.employeeId = employeeId;
        this.salary = salary;
    }

    // Method
    void displayDetails() {
        System.out.println("Employee Name: " + name);
        System.out.println("Employee ID: " + employeeId);
        System.out.println("Employee Salary: " + salary);
        System.out.println("----------------------");
    }
}

public class Constructors {

    public static void main(String[] args) {

        // Using default constructor
        Employee emp1 = new Employee();

        // Using parameterized constructor
        Employee emp2 = new Employee("Rahul", 101, 25000);

        Employee emp3 = new Employee("Priya", 102, 30000);

        emp1.displayDetails();
        emp2.displayDetails();
        emp3.displayDetails();
    }
}
