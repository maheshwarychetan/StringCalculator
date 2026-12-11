import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

public class StringCalculator {

    public int add(String numbers) {
        if (numbers.isEmpty()) {
            return 0;
        }

        String[] tokens = tokenize(numbers);
        List<Integer> parsedNumbers = parseNumbers(tokens);
        validateNoNegatives(parsedNumbers);

        return parsedNumbers.stream().mapToInt(Integer::intValue).sum();
    }

    private String[] tokenize(String numbers) {
        String delimiter = "[,\n]";
        String numbersPart = numbers;

        if (numbers.startsWith("//")) {
            int newlineIndex = numbers.indexOf("\n");
            delimiter = Pattern.quote(numbers.substring(2, newlineIndex));
            numbersPart = numbers.substring(newlineIndex + 1);
        }
        return numbersPart.split(delimiter);
    }

    private List<Integer> parseNumbers(String[] tokens) {
        List<Integer> result = new ArrayList<>();
        for (String token : tokens) {
            result.add(Integer.parseInt(token.trim()));
        }
        return result;
    }

    private void validateNoNegatives(List<Integer> numbers) {
        List<Integer> negatives = numbers.stream()
                .filter(n -> n < 0)
                .toList();

        if (!negatives.isEmpty()) {
            String message = negatives.stream()
                    .map(String::valueOf)
                    .collect(Collectors.joining(", "));
            throw new IllegalArgumentException("Negatives not allowed: " + message);
        }
    }
}