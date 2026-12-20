class Solution {
    public boolean wordBreak(String s, List<String> wordDict) {
        // Map<Integer, Boolean> dp = new HashMap<>();
        // return dfs(s, 0, new HashSet<>(wordDict), dp);
        // what is the length of the s?
        // what characters does s have?
        // what is the size of wordDictionary?
        // what characters does dictionary words consists of?
        // solution approaches:
        // 1) top down dp - dfs: TC: O(N* (L total)) SC: O(W)
        // 2) bottom up dp dynamic - TC: O(N*(L total)) SC: O(N)
        if(s == null || s.length() == 0 || wordDict == null || wordDict.isEmpty()) return false;
        // return dynamic(s, wordDict);
        TrieNode head = new TrieNode();
        for(String word: wordDict) {
            TrieNode cur = head;
            for(int i=0; i<word.length(); ++i) {
                char ch = word.charAt(i);
                TrieNode child = cur.childs[ch-'a'];
                if(child == null) {
                    child = new TrieNode();
                    cur.childs[ch-'a'] = child;
                }
                cur = child;
            }
            cur.word = true;
        }

        boolean[] dp = new boolean[s.length()+1];
        dp[0] = true;

        for(int i=0; i<s.length(); ++i) {
            if(!dp[i]) continue;
            TrieNode cur = head;
            for(int j=i; j<s.length(); ++j) {
                char ch = s.charAt(j);
                cur = cur.childs[ch-'a'];
                if(cur == null) {
                    break;
                }
                if(cur.word) {
                    dp[j+1] = true;
                }
                if(dp[s.length()]) return true;
            }
        }
        return false;
    }








    private boolean dynamic(String s, List<String> wordDict) {
        boolean[] dp = new boolean[s.length()+1];
        dp[dp.length-1] = true;
        for(int i=s.length()-1; i>=0; --i) {
            for(String word: wordDict) {
                int w = word.length();
                if(i+w <= s.length() && dp[i+w] && s.startsWith(word, i)) {
                    dp[i] = true;
                    break;
                }
            }
        }
        return dp[0];
    }



    private boolean dfs(String s, int idx, Set<String> wordDict, Map<Integer, Boolean> dp) {
        if(s.length() == idx) return true;
        Boolean subvalue = dp.get(idx);
        if(subvalue != null) return subvalue;
        for(int i=idx; i< s.length(); ++i) {
            String subString = s.substring(idx, i+1);
            if(wordDict.contains(subString)) {
                if(dfs(s, i+1, wordDict, dp)) return true;
            }
        }
        dp.put(idx, false);
        return false;
    }
}

class TrieNode {
    boolean word;
    TrieNode[] childs = new TrieNode[26];
    TrieNode() {
    }
    TrieNode(boolean word) {
        this.word = word;
    }
}
