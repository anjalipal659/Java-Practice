package LeetCodeJava;

class Node {
    Node[] children = new Node[26];
    boolean isEnd;
}

public class WordDictionary {
    private Node root = new Node();

    public void addWord(String word) {
        Node current = root;

        for (char ch : word.toCharArray()) {
            int index = ch - 'a';

            if (current.children[index] == null) {
                current.children[index] = new Node();
            }

            current = current.children[index];
        }

        current.isEnd = true;
    }

    public boolean search(String word) {
        return searchHelper(word, 0, root);
    }

    private boolean searchHelper(String word, int index, Node node) {
        if (index == word.length()) {
            return node.isEnd;
        }

        char ch = word.charAt(index);

        if (ch == '.') {
            for (Node child : node.children) {
                if (child != null &&
                    searchHelper(word, index + 1, child)) {
                    return true;
                }
            }

            return false;
        }

        int position = ch - 'a';

        if (node.children[position] == null) {
            return false;
        }

        return searchHelper(word, index + 1,
                            node.children[position]);
    }

    public static void main(String[] args) {
        WordDictionary dictionary = new WordDictionary();

        dictionary.addWord("bad");
        dictionary.addWord("dad");
        dictionary.addWord("mad");

        System.out.println(dictionary.search("pad"));
        System.out.println(dictionary.search("bad"));
        System.out.println(dictionary.search(".ad"));
        System.out.println(dictionary.search("b.."));
    }
}