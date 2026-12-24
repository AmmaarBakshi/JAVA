import java.util.*;
import java.time.*;
import java.util.stream.*;

public class LatestDeviceEvents {
    record Event(String device, Instant timestamp, String status) {}

    public static void main(String[] args) {
        List<Event> events = List.of(
            new Event("ESP32-01",
                Instant.parse("2026-12-14T10:00:00Z"), "ONLINE"),
            new Event("ESP32-01",
                Instant.parse("2026-12-14T11:00:00Z"), "OFFLINE"),
            new Event("ESP32-02",
                Instant.parse("2026-12-14T09:30:00Z"), "ONLINE"),
            new Event("ESP32-02",
                Instant.parse("2026-12-14T12:00:00Z"), "ONLINE")
        );

        Map<String, Event> latest = events.stream()
            .collect(Collectors.toMap(
                Event::device,
                event -> event,
                (a, b) -> a.timestamp().isAfter(b.timestamp())
                    ? a : b,
                TreeMap::new
            ));

        latest.forEach((device, event) ->
            System.out.println(device + " -> " + event.status())
        );
    }
}
