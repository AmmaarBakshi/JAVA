import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class GenericStreamValidator {
    record User(String name, String email, int age) {}

    public static <T> List<String> validate(
        T object,
        Map<String, Predicate<T>> rules
    ) {
        return rules.entrySet().stream()
            .filter(entry -> !entry.getValue().test(object))
            .map(Map.Entry::getKey)
            .toList();
    }

    public static void main(String[] args) {
        User user = new User(
            "Ayaan",
            "ayaanexample.com",
            16
        );

        Map<String, Predicate<User>> rules = new LinkedHashMap<>();

        rules.put("Name must not be blank",
            u -> !u.name().isBlank());

        rules.put("Email must contain @",
            u -> u.email().contains("@"));

        rules.put("Age must be at least 18",
            u -> u.age() >= 18);

        List<String> errors = validate(user, rules);

        if (errors.isEmpty()) {
            System.out.println("User is valid");
        } else {
            System.out.println("Validation errors:");

            errors.forEach(System.out::println);
        }
    }
}
