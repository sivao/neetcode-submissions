class Solution {
    public boolean wordBreak(String s, List<String> wordDict) {
        Map<Integer, Boolean> dp = new HashMap<>();
        return dfs(s, 0, new HashSet<>(wordDict), dp);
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
