public class HelloWorld {
    public static String greet(String name) {
        if (name == null || name.isBlank()) {
            return "Ola";
        }
        return "Ola, " + name.trim();
    }

    public static void main(String[] args) {
        String name = args.length == 0 ? "mundo" : args[0];
        System.out.println(greet(name));
    }
}
