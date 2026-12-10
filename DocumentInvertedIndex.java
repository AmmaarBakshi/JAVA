import java.util.*;
import java.util.stream.*;

public class DocumentInvertedIndex {
    public static void main(String[] args) {
        Map<String, String> documents = Map.of(
            "doc1", "java streams process data",
            "doc2", "java supports parallel processing",
            "doc3", "streams transform collections"
        );

        Map<String, Set<String>> index = documents.entrySet()
            .stream()
            .flatMap(entry ->
                Arrays.stream(entry.getValue().split("\\s+"))
                    .map(String::toLowerCase)
                    .map(word -> Map.entry(word, entry.getKey()))
            )
            .collect(Collectors.groupingBy(
                Map.Entry::getKey,
                TreeMap::new,
                Collectors.mapping(
                    Map.Entry::getValue,
                    Collectors.toCollection(TreeSet::new)
                )
            ));

        index.forEach((word, docs) ->
            System.out.println(word + " -> " + docs)
        );
    }
}
