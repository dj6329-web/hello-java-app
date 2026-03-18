public class HelloApp {
    public static void main(String[] args) {
        String name;

        if (args.length == 0) {
            name = "World";
        } else {
            // Using StringBuilder to join multiple names with a comma
            StringBuilder nameBuilder = new StringBuilder();
            for (int i = 0; i < args.length; i++) {
                nameBuilder.append(args[i]);
                // Add a comma and space between names, but not after the last name
                if (i < args.length - 1) {
                    nameBuilder.append(", ");
                }
            }
            name = nameBuilder.toString();
        }

        System.out.println("Hello, " + name + "!");
    }
}