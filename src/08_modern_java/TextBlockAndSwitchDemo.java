public class TextBlockAndSwitchDemo {
    public static void main(String[] args) {
        String name = "Asha";
        String json = """
            {
              "customer": "%s",
              "dish": "Biryani",
              "price": 250
            }
            """.formatted(name);
        System.out.print(json);

        String dish = "pizza";
        int minutes = switch (dish) {
            case "pizza", "burger" -> 20;
            case "biryani" -> 35;
            default -> {                                   // block branch uses yield
                System.out.println("Unknown dish, default time");
                yield 25;
            }
        };
        System.out.println("Prep time: " + minutes);
    }
}
