import java.util.Stack;

public class StackExample {
    public static void main(String[] args) {
        Stack<String> colors = new Stack<>();

        // Push elements
        colors.push("Red");
        colors.push("Green");
        colors.push("Blue");

        // Peek top element
        System.out.println("Top color: " + colors.peek());

        // Pop element
        colors.pop();

        // Print all
        System.out.println("Stack: " + colors);
    }
}
