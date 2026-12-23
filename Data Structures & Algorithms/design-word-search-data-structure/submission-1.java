class WordDictionary {

    // how many times addWord() method will be called?
    // what is the range of search word length?
    // what is the range of dictionary words length?
    // what kind of characters the words contains?
    // test case:
    // 1) input: addword("abc"), addword("adc"), search("a"): false, search("a.c"): true
    // trie data structure: 
    // addWord: TC: O(N . avgW) avgWL~ average word length
    // search:  TC: O(M . 26^d. W) W~average of word length, M ~ number of search mehtod calls, d ~ number of dots 
    // SC: O(L total) L~length of all the strings
    private TrieNode head;
    public WordDictionary() {
        head = new TrieNode();
    }

    public void addWord(String word) {
        if(word == null || word.isEmpty()) return;
        TrieNode cur = head;
        for(int i=0; i<word.length(); ++i) {
            char ch = word.charAt(i);
            TrieNode temp = cur.children[ch-'a'];
            if(temp == null) {
                temp = new TrieNode();
                cur.children[ch-'a'] = temp;
            }
            cur = temp;
        }
        cur.isWord = true;
    }

    public boolean search(String word) {
        if(word == null || word.isEmpty()) return false;
        return search(word, 0, head);
    }

    private boolean search(String word, int idx, TrieNode head) {
        TrieNode cur = head;
        for(int i=idx; i<word.length(); ++i) {
            char ch = word.charAt(i);
            if(ch == '.') {
                for(TrieNode child: cur.children) {
                    if(child != null) {
                        if(search(word, i+1, child)) return true;
                    }
                }
                return false;
            }
            cur = cur.children[ch-'a'];
            if(cur == null) return false;
        }
        return cur.isWord;
    }
}



class TrieNode {
    boolean isWord;
    TrieNode[] children = new TrieNode[26];
}