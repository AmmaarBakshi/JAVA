import java.util.*;
import java.util.stream.*;

public class StockMovingAverage {
    public static void main(String[] args) {
        List<Double> prices = List.of(
            100.0, 110.0, 120.0,
            130.0, 140.0, 150.0
        );

        int window = 3;

        List<Double> averages = IntStream.rangeClosed(
                0, prices.size() - window
            )
            .mapToObj(i ->
                prices.subList(i, i + window)
                    .stream()
                    .mapToDouble(Double::doubleValue)
                    .average()
                    .orElse(0)
            )
            .toList();

        System.out.println(averages);
    }
}
