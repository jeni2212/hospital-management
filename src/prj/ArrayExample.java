package prj;

import java.util.ArrayList;

public class ArrayExample {
    public static void main(String[] args) {
        // Creating an ArrayList of Strings
        ArrayList<String> fruits = new ArrayList<>();

        // Adding elements
        fruits.add("Apple");
        fruits.add("Banana");
        fruits.add("Mango");

        // Accessing elements
        System.out.println("First fruit: " + fruits.get(0));

        // Updating an element
        fruits.set(1, "Orange");

        // Removing an element
        fruits.remove("Mango");

        // Iterating over elements
        System.out.println("Fruit List:");
        for (String fruit : fruits) {
            System.out.println(fruit);
        }

        // Checking if an element exists
        if (fruits.contains("Apple")) {
            System.out.println("Apple is in the list.");
        }

        // Getting size of ArrayList
        System.out.println("Total fruits: " + fruits.size());
    }
}
