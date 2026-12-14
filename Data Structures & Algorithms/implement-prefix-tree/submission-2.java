class PrefixTree {

    // what is the length of word?
    // 
    // SC:O(26 * N * W)
    // Node head;
    Node head;
    public PrefixTree() {
        head = new Node();
    }
    
    // TC:O(W)
    public void insert(String word) {
        if(word == null) return;
        Node cur = head;
        for(int i=0; i<word.length(); ++i) {
            char c = word.charAt(i);
            Node child = cur.childs.get(c);
            if(child == null) {
                Node temp = new Node(c);
                cur.childs.put(c, temp);
                child = temp;
            }
            cur = child;
        }
        cur.word = true;
    }

    // TC:O(W)
    public boolean search(String word) {
        if(word == null) return false;
        Node node = find(word);
        if(node == null) return false;
        return node.word;
    }

    // TC:O(P)
    public boolean startsWith(String prefix) {
        if(prefix == null) return false;
        return find(prefix) != null;
    }

    private Node find(String prefix) {
        Node cur = head;
        for(int i=0; i<prefix.length(); ++i) {
            char c = prefix.charAt(i);
            Node child = cur.childs.get(c);
            if(child == null) return null;
            cur = child;
        }
        return cur;
    }
}


class Node {
    char c;
    boolean word;
    Map<Character, Node> childs = new HashMap<>();
    // Node[] child = new Node[26];

    Node() {
    }

    Node(char c) {
        this.c = c;
    }

    Node(char c, boolean word) {
        this.c = c;
        this.word = word;
    }
}


/**
 * Your Trie object will be instantiated and called as such:
 * Trie obj = new Trie();
 * obj.insert(word);
 * boolean param_2 = obj.search(word);
 * boolean param_3 = obj.startsWith(prefix);
 */