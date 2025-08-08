import java.util.ArrayList;

public class ArrayListExample {
    public static void main(String[] args) {
        ArrayList<String> fruits = new ArrayList<>();

        // Add elements
        fruits.add("Apple");
        fruits.add("Banana");
        fruits.add("Cherry");

        // Access element by index
        System.out.println("First fruit: " + fruits.get(0));

        // Modify element
        fruits.set(1, "Blueberry");

        // Remove element
        fruits.remove("Cherry");

        // Print all
        System.out.println("ArrayList: " + fruits);
    }
}
