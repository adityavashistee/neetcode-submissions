class PrefixTree {

    class TrieNode {
        Character data;
        TrieNode[] children;
        boolean isEndOfWord;

        public TrieNode(char c) {
            data = c;
            children = new TrieNode[27];
        }
    }

    TrieNode root;
    public PrefixTree() {
        root = new TrieNode('-');
    }

    public void insert(String word) {
        char[] ch = word.toCharArray();
        insert(ch, 0, root);
    }

    private void insert(char[] ch, int i, TrieNode node) {
        if (i == ch.length) {
            return;
        }
        int index = ch[i] - 'a';
        if (node.children[index] == null) {
            node.children[index] = new TrieNode(ch[i]);
        }
        if (i == ch.length - 1) {
            node.children[index].isEndOfWord = true;
        }
        insert(ch, i + 1, node.children[index]);
    }

    public boolean search(String word) {
        char[] ch = word.toCharArray();
        return search(ch, root.children[ch[0]-'a'], 0);
    }

    private boolean search(char[] ch, TrieNode node, int index) {
        if (node == null) {
            return false;
        }

        if(node.data != ch[index]) {
            return false;
        }

        if(index == ch.length - 1 ) {
            return node.isEndOfWord;
        }

        return search(ch, node.children[ch[index+1] - 'a'], index+1);
    }

    public boolean startsWith(String prefix) {
        char[] ch = prefix.toCharArray(); //[a,p,p]
        return startsWith(ch, root.children[ch[0]-'a'], 0); // ([a,p,p], (0), 0)
    }

    private boolean startsWith(char[] ch, TrieNode node, int index) {
        if (node == null) {
            return false;
        }

        if(node.data != ch[index]) {
            return false;
        }

        if (index == ch.length-1) {
            return true;
        }

        return startsWith(ch, node.children[ch[index+1] - 'a'], index+1);
    }
}
