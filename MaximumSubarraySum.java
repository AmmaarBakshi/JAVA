import java.util.*;
import java.util.stream.*;

public class MaximumSubarraySum {
    public static void main(String[] args) {
        List<Integer> numbers = List.of(
            -2, 1, -3, 4, -1, 2, 1, -5, 4
        );

        int maxSum = IntStream.range(0, numbers.size())
            .map(start ->
                IntStream.range(start + 1, numbers.size() + 1)
                    .map(end ->
                        numbers.subList(start, end)
                            .stream()
                            .mapToInt(Integer::intValue)
                            .sum()
                    )
                    .max()
                    .orElse(Integer.MIN_VALUE)
            )
            .max()
            .orElse(0);

        System.out.println("Maximum subarray sum: " + maxSum);
    }
}
