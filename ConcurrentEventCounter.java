import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.util.stream.*;

public class ConcurrentEventCounter {
    public static void main(String[] args) {
        List<String> events = List.of(
            "LOGIN", "LOGOUT", "LOGIN",
            "PURCHASE", "LOGIN", "LOGOUT",
            "PURCHASE", "LOGIN"
        );

        ConcurrentMap<String, Long> counts =
            events.parallelStream()
                .collect(Collectors.groupingByConcurrent(
                    Function.identity(),
                    Collectors.counting()
                ));

        counts.entrySet().stream()
            .sorted(Map.Entry.comparingByKey())
            .forEach(System.out::println);
    }
}
