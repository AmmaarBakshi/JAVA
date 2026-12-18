import java.util.*;
import java.util.stream.*;

public class LogSeverityAnalyzer {
    record Log(String service, String severity, String message) {}

    public static void main(String[] args) {
        List<Log> logs = List.of(
            new Log("API", "ERROR", "Database unavailable"),
            new Log("API", "INFO", "Request received"),
            new Log("AUTH", "ERROR", "Invalid credentials"),
            new Log("API", "WARNING", "High latency"),
            new Log("AUTH", "INFO", "User logged out")
        );

        Map<String, Map<String, Long>> report = logs.stream()
            .collect(Collectors.groupingBy(
                Log::service,
                TreeMap::new,
                Collectors.groupingBy(
                    Log::severity,
                    TreeMap::new,
                    Collectors.counting()
                )
            ));

        report.forEach((service, severities) -> {
            System.out.println("\n" + service);

            severities.forEach((severity, count) ->
                System.out.println(severity + " = " + count)
            );
        });
    }
}
