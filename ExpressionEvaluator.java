import java.util.*;
import java.util.stream.*;

public class ExpressionEvaluator {
    public static void main(String[] args) {
        String expression = "10 + 5 * 2 - 8";

        List<String> tokens = Arrays.stream(
            expression.split("\\s+")
        ).toList();

        Deque<Integer> numbers = new ArrayDeque<>();
        Deque<String> operators = new ArrayDeque<>();

        Map<String, Integer> precedence = Map.of(
            "+", 1, "-", 1, "*", 2, "/", 2
        );

        for (String token : tokens) {
            if (token.matches("-?\\d+")) {
                numbers.push(Integer.parseInt(token));
            } else {
                while (!operators.isEmpty()
                    && precedence.get(operators.peek())
                        >= precedence.get(token)) {
                    calculate(numbers, operators.pop());
                }

                operators.push(token);
            }
        }

        while (!operators.isEmpty()) {
            calculate(numbers, operators.pop());
        }

        System.out.println("Result: " + numbers.pop());
    }

    static void calculate(Deque<Integer> numbers, String operator) {
        int b = numbers.pop();
        int a = numbers.pop();

        int result = switch (operator) {
            case "+" -> a + b;
            case "-" -> a - b;
            case "*" -> a * b;
            case "/" -> a / b;
            default -> throw new IllegalArgumentException(operator);
        };

        numbers.push(result);
    }
}
