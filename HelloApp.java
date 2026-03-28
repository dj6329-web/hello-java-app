public class HelloApp {
    public static void main(String[] args) {
        String name;

        if (args.length == 0) {
            name = "World";
        } else {
            StringBuilder nameBuilder = new StringBuilder();
            
            // Append every name followed by a comma and space
            for (String val : args) {
                nameBuilder.append(val).append(", ");
            }

            // Remove the trailing delimiter (the last ", ")
            name = nameBuilder.substring(0, nameBuilder.length() - 2);
        }

        System.out.println("Hello, " + name + "!");
    }
}