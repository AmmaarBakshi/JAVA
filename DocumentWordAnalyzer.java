import java.util.*;
import java.util.stream.*;

public class DocumentWordAnalyzer {
    public static void main(String[] args) {
        Map<String, String> documents = Map.of(
            "Document-A", "Java programming language",
            "Document-B", "Advanced stream operations",
            "Document-C", "Concurrent programming techniques"
        );

        Map<String, String> longestWords = documents.entrySet()
            .stream()
            .collect(Collectors.toMap(
                Map.Entry::getKey,
                entry -> Arrays.stream(
                        entry.getValue().split("\\s+")
                    )
                    .max(
                        Comparator.comparingInt(String::length)
                            .thenComparing(Comparator.reverseOrder())
                    )
                    .orElse("")
            ));

        longestWords.forEach((document, word) ->
            System.out.println(document + " -> " + word)
        
