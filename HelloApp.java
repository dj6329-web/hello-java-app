public class HelloApp {
    public static void main(String[] args) {
        String names;

        // Check if any arguments were provided
        if (args.length > 0) {
            // Join all arguments with a comma-space delimiter
            names = String.join(", ", args);
        } else {
            // Default value if no arguments exist
            names = "World";
        }

        System.out.println("Hello, " + names + "!");
    }
}