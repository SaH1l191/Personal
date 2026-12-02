
import java.util.regex.Pattern;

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

        String regex = "Hello";
        System.out.println(Pattern.matches(regex, "Hello"));

        String chained = "Lets-break-this-chain-and-be-free-!";
        regex = "-";
        String[] free = chained.split(regex);
        for (String c : free) {
            System.out.println(c);
        }

        String emailIdRegex = "([A-Za-z0-9-_]+)[@]([a-z]+)[.](com|org)";

    }

}
