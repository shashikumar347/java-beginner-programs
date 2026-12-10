
class Employee {

    // Fields
    String name;
    int employeeId;
    double salary;

    // Method
    void displayDetails() {
        System.out.println("Employee Name: " + name);
        System.out.println("Employee ID: " + employeeId);
        System.out.println("Employee Salary: " + salary);
        System.out.println("----------------------");
    }
}

public class MultipleObjects {

    public static void main(String[] args) {

        // First object
        Employee emp1 = new Employee();
        emp1.name = "Rahul";
        emp1.employeeId = 101;
        emp1.salary = 25000;

        // Second object
        Employee emp2 = new Employee();
        emp2.name = "Priya";
        emp2.employeeId = 102;
        emp2.salary = 30000;

        // Third object
        Employee emp3 = new Employee();
        emp3.name = "Kiran";
        emp3.employeeId = 103;
        emp3.salary = 35000;

        // Calling methods
        emp1.displayDetails();
        emp2.displayDetails();
        emp3.displayDetails();
    }
}
