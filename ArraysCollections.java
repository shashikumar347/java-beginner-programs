import java.util.ArrayList;

public class ArraysCollections {

    public static void main(String[] args) {

        // Array
        int[] numbers = {10, 20, 30, 40, 50};

        System.out.println("Array Elements:");

        for (int number : numbers) {
            System.out.println(number);
        }

        // ArrayList
        ArrayList<String> names = new ArrayList<>();

        names.add("Raj");
        names.add("John");
        names.add("David");

        System.out.println("\nArrayList Elements:");

        for (String name : names) {
            System.out.println(name);
        }

        // Remove an element
        names.remove("John");

        System.out.println("\nAfter Removing John:");

        System.out.println(names);

        System.out.println("Total Names: " + names.size());
    }
}