import java.util.LinkedList;

public class LinkedListExample {
    public static void main(String[] args) {
        LinkedList<String> animals = new LinkedList<>();

        // Add elements
        animals.add("Dog");
        animals.add("Cat");
        animals.addFirst("Horse"); // Add at start
        animals.addLast("Rabbit"); // Add at end

        // Access element
        System.out.println("First animal: " + animals.getFirst());

        // Remove element
        animals.remove("Cat");

        // Print all
        System.out.println("LinkedList: " + animals);
    }
}
