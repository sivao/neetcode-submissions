class WordDictionary {

    // how many times addWord() method will be called?
    // what is the range of search word length?
    // what is the range of dictionary words length?
    // what kind of characters the words contains?
    // test case:
    // 1) input: addword("abc"), addword("adc"), search("a"): [], search("a.c"): ["abc","adc"]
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
            TrieNode temp = cur.childs.get(ch);
            if(temp == null) {
                temp = new TrieNode();
                cur.childs.put(ch, temp);
            }
            cur = temp;
        }
        cur.word = true;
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
                for(int j=0; j<26; ++j) {
                    char tempCh = (char) (j+'a');
                    TrieNode temp = cur.childs.get(tempCh);
                    if(temp != null) {
                        if(search(word, i+1, temp)) return true;
                    }
                }
                return false;
            }
            cur = cur.childs.get(ch);
            if(cur == null) return false;
        }
        return cur.word;
    }
}



class TrieNode {
    boolean word;
    Map<Character, TrieNode> childs = new HashMap<>();
    public String toString() {
        return "{word="+word+", childs="+childs+"}";
    }
}