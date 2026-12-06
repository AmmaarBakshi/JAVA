import java.util.*;
import java.util.concurrent.*;
import java.util.stream.*;

public class AsyncTaskPipeline {
    public static void main(String[] args) {
        List<Integer> tasks = List.of(2, 4, 6, 8, 10);

        List<CompletableFuture<Integer>> futures = tasks.stream()
            .map(number -> CompletableFuture.supplyAsync(
                () -> number * number
            ))
            .toList();

        CompletableFuture<Void> all =
            CompletableFuture.allOf(
                futures.toArray(new CompletableFuture[0])
            );

        List<Integer> results = all.thenApply(v ->
            futures.stream()
                .map(CompletableFuture::join)
                .toList()
        ).join();

        System.out.println(results);
    }
}
