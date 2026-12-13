import java.util.*;
import java.util.stream.*;

public class EventSourcedAccount {
    record AccountEvent(
        String account,
        String event,
        double amount
    ) {}

    public static void main(String[] args) {
        List<AccountEvent> events = List.of(
            new AccountEvent("A101", "DEPOSIT", 10000),
            new AccountEvent("A101", "WITHDRAW", 2000),
            new AccountEvent("A101", "DEPOSIT", 5000),
            new AccountEvent("A101", "WITHDRAW", 1000)
        );

        double balance = events.stream()
            .mapToDouble(e ->
                switch (e.event()) {
                    case "DEPOSIT" -> e.amount();
                    case "WITHDRAW" -> -e.amount();
                    default -> 0;
                }
            )
            .sum();

        System.out.println("Final balance: " + balance);
    }
}
