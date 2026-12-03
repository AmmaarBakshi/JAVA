import java.util.*;
import java.util.stream.*;

public class CustomStringCollector {
    static class StringAccumulator {
        StringBuilder builder = new StringBuilder();

        void add(String value) {
            if (!builder.isEmpty()) {
                builder.append(" | ");
            }
            builder.append(value);
        }

        StringAccumulator combine(StringAccumulator other) {
            if (!other.builder.isEmpty()) {
                if (!builder.isEmpty()) {
                    builder.append(" | ");
                }
                builder.append(other.builder);
            }
            return this;
        }

        String finish() {
            return builder.toString();
        }
    }

    public static void main(String[] args) {
        List<String> languages = List.of(
            "Java", "Rust", "Python", "Go"
        );

        String result = languages.stream().collect(
            StringAccumulator::new,
            StringAccumulator::add,
            StringAccumulator::combine
        ).finish();

        System.out.println(result);
    }
}
