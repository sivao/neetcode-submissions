class Solution {
    public List<List<String>> partition(String s) {
        List<List<String>> res = new ArrayList<>();
        if(s == null || s.length() == 0) return res;
        dfs(res, new ArrayList<>(), s, 0);
        return res;
    }

    private void dfs(List<List<String>> res, List<String> set, String s, int idx) {
        if(idx == s.length()) {
            res.add(new ArrayList<>(set));
            return;
        }
        for(int i=idx; i<s.length(); ++i) {
            String str = s.substring(idx, i+1);
            if(palindrome(str)) {
                set.add(str);
                dfs(res, set, s, i+1);
                set.remove(set.size()-1);
            }
        }
    }

    private boolean palindrome(String sb) {
        int i=0;
        int j=sb.length()-1;
        while(i < j) {
            if(sb.charAt(i) != sb.charAt(j)) return false;
            ++i;
            --j;
        }
        return true;
    }
}
