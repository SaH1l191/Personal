
public class Learn {

    public static void main(String[] args) {
        // System.out.println(5 + 7 / 2.0);

        // String cardType = "business";
        // int creditScore = switch (cardType) {
        //     case "business" ->
        //         700;
        //     case "personal" ->
        //         650;
        //     default ->
        //         600;
        // };
        String result = switch (2) {
            case 2 -> {
                yield "Hello";
            }
            default ->
                "Unknown";
        };
        System.err.println("Result: " + result);
    }
}
