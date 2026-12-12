import java.util.*;
import java.util.stream.*;

public class PairSumFinder {
    public static void main(String[] args) {
        List<Integer> numbers = List.of(2, 4, 3, 5, 7, 8, 1);
        int target = 9;

        List<String> pairs = IntStream.range(0, numbers.size())
            .boxed()
            .flatMap(i ->
                IntStream.range(i + 1, numbers.size())
                    .filter(j ->
                        numbers.get(i) + numbers.get(j) == target
                    )
                    .mapToObj(j ->
                        numbers.get(i) + " + " + numbers.get(j)
                    )
            )
            .toList();

        pairs.forEach(System.out::println);
    }
}
