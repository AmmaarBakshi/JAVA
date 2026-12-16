import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class GenericSearchEngine {
    record Product(
        String name,
        String category,
        double price,
        int rating
    ) {}

    public static <T> List<T> search(
        Collection<T> data,
        List<Predicate<T>> filters
    ) {
        return data.stream()
            .filter(item ->
                filters.stream().allMatch(filter -> filter.test(item))
            )
            .toList();
    }

    public static void main(String[] args) {
        List<Product> products = List.of(
            new Product("Laptop", "Electronics", 80000, 5),
            new Product("Phone", "Electronics", 40000, 4),
            new Product("Tablet", "Electronics", 25000, 5),
            new Product("Chair", "Furniture", 7000, 3)
        );

        List<Predicate<Product>> filters = List.of(
            p -> p.category().equals("Electronics"),
            p -> p.price() < 50000,
            p -> p.rating() >= 4
        );

        List<Product> results = search(products, filters);

        results.forEach(System.out::println);
    }
}
