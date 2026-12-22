import java.util.*;
import java.util.stream.*;

public class WeightedAverageCollector {
    record Score(double value, double weight) {}

    static class WeightedStats {
        double weightedSum;
        double totalWeight;

        void add(Score score) {
            weightedSum += score.value() * score.weight();
            totalWeight += score.weight();
        }

        WeightedStats combine(WeightedStats other) {
            weightedSum += other.weightedSum;
            totalWeight += other.totalWeight;
            return this;
        }

        double average() {
            return totalWeight == 0
                ? 0
                : weightedSum / totalWeight;
        }
    }

    public static void main(String[] args) {
        List<Score> scores = List.of(
            new Score(90, 3),
            new Score(80, 2),
            new Score(70, 1)
        );

        WeightedStats stats = scores.stream().collect(
            WeightedStats::new,
            WeightedStats::add,
            WeightedStats::combine
        );

        System.out.println("Weighted average: " + stats.average());
    }
}
