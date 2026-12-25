class TrieNode {
    TrieNode[] children = new TrieNode[26];
    boolean isEndOfWord = false;
}
class PrefixTree {

    TrieNode root;

    public PrefixTree() {
         root = new TrieNode();
    }

    public void insert(String word) {
        char[] ch = word.toCharArray();
        TrieNode node = root;
        for(char c: ch) {
            if(node.children[c-'a'] == null)
                node.children[c-'a'] = new TrieNode();
            node = node.children[c-'a'];
        }
        node.isEndOfWord = true;
    }

    public boolean search(String word) {
        char[] ch = word.toCharArray();
        TrieNode node = root;
        for(char c: ch) {
            if(node.children[c-'a'] == null) {
                return false;
            }
            node = node.children[c-'a'];
        }
        return node.isEndOfWord;
    }

    public boolean startsWith(String prefix) {
        char[] ch = prefix.toCharArray();
        TrieNode node = root;
        for(char c: ch) {
            if(node.children[c-'a'] == null) {
                return false;
            }
            node = node.children[c-'a'];
        }
        return true;
    }
}
