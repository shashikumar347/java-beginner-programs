
class Employee {

    // Private fields
    private String name;
    private int employeeId;
    private double salary;

    // Setter methods
    public void setName(String name) {
        this.name = name;
    }

    public void setEmployeeId(int employeeId) {
        this.employeeId = employeeId;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    // Getter methods
    public String getName() {
        return name;
    }

    public int getEmployeeId() {
        return employeeId;
    }

    public double getSalary() {
        return salary;
    }
}

public class Encapsulation {

    public static void main(String[] args) {

        Employee emp = new Employee();

        // Setting values using setters
        emp.setName("Rahul");
        emp.setEmployeeId(101);
        emp.setSalary(25000);

        // Getting values using getters
        System.out.println("Employee Name: " + emp.getName());
        System.out.println("Employee ID: " + emp.getEmployeeId());
        System.out.println("Employee Salary: " + emp.getSalary());
    }
}
