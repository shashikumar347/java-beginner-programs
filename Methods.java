public class Methods {

    // Addition Method
    static int add(int a, int b) {
        return a + b;
    }

    // Subtraction Method
    static int subtract(int a, int b) {
        return a - b;
    }

    // Multiplication Method
    static int multiply(int a, int b) {
        return a * b;
    }

    // Display Method
    static void displayMessage() {
        System.out.println("Welcome to Java Programming");
    }

    public static void main(String[] args) {

        System.out.println("Addition: " + add(10, 20));

        System.out.println("Subtraction: " + subtract(20, 10));

        System.out.println("Multiplication: " + multiply(5, 4));

        displayMessage();
    }
}