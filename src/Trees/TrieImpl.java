package Trees;

public class TrieImpl {

    class TrieNode {
        TrieNode[] children;
        boolean isEndOfWord;

        TrieNode() {
            children = new TrieNode[26];
            isEndOfWord = false;
        }
    }

    private TrieNode root;

    public TrieImpl() {
        root = new TrieNode();
    }

    //   root -> [[0,1 ,2 , ,..], false]
    //                 [0-26,false]
    //                [true]       current
    //                    [r truue]
    // Insert
    public void insert(String word) {

        TrieNode current = root;

        for (int i = 0; i < word.length(); i++) {

            int index = word.charAt(i) - 'a';//

            if (current.children[index] == null) {
                current.children[index] = new TrieNode();
            }

            current = current.children[index];
        }

        current.isEndOfWord = true;
    }

    // Search
    public boolean search(String word) {

        TrieNode current = root;

        for (int i = 0; i < word.length(); i++) {

            int index = word.charAt(i) - 'a';

            if (current.children[index] == null) {
                return false;
            }

            current = current.children[index];
        }

        return current.isEndOfWord;
    }

    // Check whether a prefix exists
    public boolean startsWith(String prefix) {

        TrieNode current = root;

        for (int i = 0; i < prefix.length(); i++) {

            int index = prefix.charAt(i) - 'a';

            if (current.children[index] == null) {
                return false;
            }

            current = current.children[index];
        }

        return true;
    }

    static void main() {
        TrieImpl trie = new TrieImpl();

        trie.insert("car");
        trie.insert("care");
        trie.insert("cat");
        trie.insert("dog");

        System.out.println(trie.search("ca"));
        System.out.println(trie.startsWith("ca"));
    }
}
