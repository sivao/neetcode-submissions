class Solution {
    public boolean wordBreak(String s, List<String> wordDict) {
        // Map<Integer, Boolean> dp = new HashMap<>();
        // return dfs(s, 0, new HashSet<>(wordDict), dp);
        // what is the length of the s?
        // what characters does s have?
        // what is the size of wordDictionary?
        // what characters does dictionary words consists of?
        // solution approaches:
        // 1) top down dp - dfs: TC: O(N*N*W) SC: O(W)
        // 2) bottom up dp dynamic - TC: O(N*N*W) SC: O(N)
        if(s == null || s.length() == 0) return false;
        return dynamic(s, wordDict);
    }

    private boolean dynamic(String s, List<String> wordDict) {
        boolean[] dp = new boolean[s.length()+1];
        dp[dp.length-1] = true;
        for(int i=s.length()-1; i>=0; --i) {
            for(String word: wordDict) {
                if(i+word.length() <= s.length()) {
                    String substring = s.substring(i, i+word.length());
                    if(substring.equals(word)) {
                        if(dp[i+word.length()]) {
                            dp[i] = true;
                        }
                    }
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
