public class Operators {

    public static void main(String[] args) {

        int a = 20;
        int b = 10;

        // Arithmetic Operators
        System.out.println("Addition: " + (a + b));
        System.out.println("Subtraction: " + (a - b));
        System.out.println("Multiplication: " + (a * b));
        System.out.println("Division: " + (a / b));
        System.out.println("Modulus: " + (a % b));

        // Comparison Operators
        System.out.println("Greater than: " + (a > b));
        System.out.println("Less than: " + (a < b));
        System.out.println("Equal: " + (a == b));

        // Logical Operators
        System.out.println("AND: " + (a > 5 && b > 5));
        System.out.println("OR: " + (a > 5 || b < 5));
        System.out.println("NOT: " + !(a > b));

        // Assignment Operators
        int c = 10;
        c += 5;

        System.out.println("Assignment: " + c);
    }
}