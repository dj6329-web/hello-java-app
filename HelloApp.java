public class HelloApp {
    public static void main(String[] args) {
        // 1. Set a default value
        String name = "World";

        // 2. Check if a command-line argument was actually provided
        if (args.length > 0) {
            name = args[0]; // Use the provided name instead
        }

        // 3. Print the greeting
        System.out.println("Hello, " + name + "!");
    }
}