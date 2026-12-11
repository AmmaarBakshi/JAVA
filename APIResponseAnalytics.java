import java.util.*;
import java.util.stream.*;

public class APIResponseAnalytics {
    record Request(String endpoint, long responseTime) {}

    public static void main(String[] args) {
        List<Request> requests = List.of(
            new Request("/users", 100),
            new Request("/users", 200),
            new Request("/users", 150),
            new Request("/orders", 300),
            new Request("/orders", 400),
            new Request("/orders", 500)
        );

        Map<String, Double> medians = requests.stream()
            .collect(Collectors.groupingBy(
                Request::endpoint,
                TreeMap::new,
                Collectors.collectingAndThen(
                    Collectors.mapping(
                        Request::responseTime,
                        Collectors.toList()
                    ),
                    values -> {
                        List<Long> sorted = values.stream()
                            .sorted()
                            .toList();

                        int n = sorted.size();

                        return n % 2 == 1
                            ? (double) sorted.get(n / 2)
                            : ((double) sorted.get(n / 2 - 1)
                                + sorted.get(n / 2)) / 2;
                    }
                )
            ));

        medians.forEach((endpoint, median) ->
            System.out.println(endpoint + " -> " + median + " ms")
        );
    }
}
