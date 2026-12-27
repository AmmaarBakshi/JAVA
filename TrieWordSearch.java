import java.util.*;

public class TrieWordSearch {
    static class Node {
        Map<Character, Node> children = new HashMap<>();
        boolean terminal;
    }

    static class Trie {
        Node root = new Node();

        void insert(String word) {
            Node current = root;

            for (char c : word.toCharArray()) {
                current = current.children.computeIfAbsent(
                    c, key -> new Node()
                );
            }

            current.terminal = true;
        }

        boolean startsWith(String prefix) {
            Node current = root;

            for (char c : prefix.toCharArray()) {
                current = current.children.get(c);

                if (current == null) return false;
            }

            return true;
        }

        List<String> findAll(String prefix) {
            Node current = root;

            for (char c : prefix.toCharArray()) {
                current = current.children.get(c);

                if (current == null) return List.of();
            }

            List<String> results = new ArrayList<>();
            collect(current, new StringBuilder(prefix), results);

            return results.stream().sorted().toList();
        }

        void collect(Node node, StringBuilder path,
                     List<String> results) {
            if (node.terminal) {
                results.add(path.toString());
            }

            node.children.entrySet().stream()
                .sorted(Map.Entry.comparingByKey())
                .forEach(entry -> {
                    path.append(entry.getKey());
                    collect(entry.getValue(), path, results);
                    path.deleteCharAt(path.length() - 1);
                });
        }
    }

    public static void main(String[] args) {
        Trie trie = new Trie();

        List.of("java", "javascript", "javadoc",
                "rust", "ruby", "python")
            .stream()
            .forEach(trie::insert);

        System.out.println(trie.findAll("ja"));
    }
}
