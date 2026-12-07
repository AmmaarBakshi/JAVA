import java.util.*;
import java.util.stream.*;

public class AccountBalanceAnalytics {
    record Transaction(String account, double amount, String type) {}

    public static void main(String[] args) {
        List<Transaction> transactions = List.of(
            new Transaction("A101", 5000, "CREDIT"),
            new Transaction("A101", 1000, "DEBIT"),
            new Transaction("A102", 7000, "CREDIT"),
            new Transaction("A102", 2000, "DEBIT"),
            new Transaction("A101", 3000, "CREDIT")
        );

        Map<String, Double> balances = transactions.stream()
            .collect(Collectors.groupingBy(
                Transaction::account,
                TreeMap::new,
                Collectors.summingDouble(t ->
                    t.type().equals("CREDIT")
                        ? t.amount()
                        : -t.amount()
                )
            ));

        balances.forEach((account, balance) ->
            System.out.println(account + " = ₹" + balance)
        );
    }
}
