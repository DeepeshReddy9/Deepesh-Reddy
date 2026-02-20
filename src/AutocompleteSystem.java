import java.util.*;

class AutocompleteSystem {

    class TrieNode {
        Map<Character, TrieNode> children = new HashMap<>();
        boolean isEnd;
    }

    private TrieNode root = new TrieNode();
    private Map<String, Integer> frequency = new HashMap<>();

    public void insert(String word) {

        frequency.put(word,
                frequency.getOrDefault(word, 0) + 1);

        TrieNode node = root;

        for (char c : word.toCharArray()) {
            node = node.children
                    .computeIfAbsent(c, k -> new TrieNode());
        }

        node.isEnd = true;
    }

    public List<String> search(String prefix) {

        List<String> result = new ArrayList<>();
        TrieNode node = root;

        for (char c : prefix.toCharArray()) {

            if (!node.children.containsKey(c))
                return result;

            node = node.children.get(c);
        }

        dfs(node, prefix, result);

        result.sort((a, b) ->
                frequency.get(b) - frequency.get(a));

        return result;
    }

    private void dfs(TrieNode node,
                     String word,
                     List<String> result) {

        if (node.isEnd)
            result.add(word);

        for (char c : node.children.keySet())
            dfs(node.children.get(c),
                    word + c,
                    result);
    }

    public static void main(String[] args) {

        AutocompleteSystem system =
                new AutocompleteSystem();

        system.insert("java");
        system.insert("java");
        system.insert("javascript");
        system.insert("javadoc");
        system.insert("python");
        system.insert("javafx");

        System.out.println("Search: jav");
        System.out.println(system.search("jav"));
    }
}