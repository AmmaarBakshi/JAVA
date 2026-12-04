import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class FirstUniqueCharacter {
    public static void main(String[] args) {
        String input = "swiss";

        Map<Character, Long> frequency = input.chars()
            .mapToObj(c -> (char) c)
            .collect(Collectors.groupingBy(
                Function.identity(),
                LinkedHashMap::new,
                Collectors.counting()
            ));

        Optional<Character> result = input.chars()
            .mapToObj(c -> (char) c)
            .filter(ch -> frequency.get(ch) == 1)
            .findFirst();

        System.out.println(result.orElse(null));
    }
}
