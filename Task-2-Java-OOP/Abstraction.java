
abstract class Employee {

    String name;

    Employee(String name) {
        this.name = name;
    }

    // Abstract method
    abstract void calculateSalary();

    // Normal method
    void displayName() {
        System.out.println("Employee Name: " + name);
    }
}

// Interface
interface Work {

    void performWork();
}

// Child class
class Developer extends Employee implements Work {

    Developer(String name) {
        super(name);
    }

    // Implementing abstract method
    @Override
    void calculateSalary() {
        System.out.println("Developer Salary: 40000");
    }

    // Implementing interface method
    @Override
    public void performWork() {
        System.out.println("Developer writes Java code.");
    }
}

public class Abstraction {

    public static void main(String[] args) {

        Developer developer = new Developer("Rahul");

        developer.displayName();
        developer.calculateSalary();
        developer.performWork();
    }
}
