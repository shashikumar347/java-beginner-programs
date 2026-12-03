public class TypeConversion {

    public static void main(String[] args) {

        // Implicit Conversion
        int number = 100;

        double decimal = number;

        System.out.println("Implicit Conversion: " + decimal);

        // Explicit Conversion
        double price = 99.99;

        int convertedPrice = (int) price;

        System.out.println("Explicit Conversion: " + convertedPrice);

        // String to Integer
        String value = "500";

        int result = Integer.parseInt(value);

        System.out.println("String to Integer: " + result);

        // Integer to String
        int age = 24;

        String text = String.valueOf(age);

        System.out.println("Integer to String: " + text);
    }
}