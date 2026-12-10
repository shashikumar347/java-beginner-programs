
class Calculator {

    // Method overloading
    int add(int a, int b) {
        return a + b;
    }

    int add(int a, int b, int c) {
        return a + b + c;
    }
}

class Employee {

    void displayRole() {
        System.out.println("Employee works in the company.");
    }
}

// Method overriding
class Manager extends Employee {

    @Override
    void displayRole() {
        System.out.println("Manager manages the team.");
    }
}

public class Polymorphism {

    public static void main(String[] args) {

        // Method overloading
        Calculator calculator = new Calculator();

        System.out.println("Sum of two numbers: " + calculator.add(10, 20));
        System.out.println("Sum of three numbers: " + calculator.add(10, 20, 30));

        // Method overriding
        Employee emp = new Employee();
        emp.displayRole();

        Manager manager = new Manager();
        manager.displayRole();
    }
}
