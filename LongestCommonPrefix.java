import java.util.*;
import java.util.stream.*;

public class LongestCommonPrefix {
    public static void main(String[] args) {
        List<String> words = List.of(
            "programming",
            "program",
            "progress",
            "projection"
        );

        String prefix = words.stream()
            .reduce((a, b) -> {
                int length = Math.min(a.length(), b.length());

                int i = 0;

                while (i < length && a.charAt(i) == b.charAt(i)) {
                    i++;
                }

                return a.substring(0, i);
            })
            .orElse("");

        System.out.println("Common prefix: " + prefix);
    }
}
