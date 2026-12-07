class Solution {
    public List<String> generateParenthesis(int n) {
        // what is the size of n?
        // what would be the output of this?
        // test cases;
        // 3) input: 0, output: []
        // 1) input: 1, output: ["()"]
        // 2) input: 2, output: ["(())","()()"]
        // 3) input: 3, output: ["((()))","(()())", "(())()", , "()(())", "()()()"]
        // solution approaches:
        // 1) dfs validating the strings after generation. TC: O(N.2^2N), SC:O(N)
        // 2) dfs validating the the start and close indices at first. TC: O(4^N/sqrtN), SC:O(N)
        if(n<=0) return new ArrayList();
        List<String> res = new ArrayList<>();
        dfs(n, 0, 0, new StringBuilder(), res);
        return res;
    }

    private void dfs(int n, int start, int close, StringBuilder sb, List<String> res) {
        if(close == n) {
            res.add(sb.toString());
            return;
        }
        if(start < n) {
            dfs(n, start+1, close, sb.append("("), res);
            sb.deleteCharAt(sb.length()-1);
        } 
        if(close < start) {
            dfs(n, start, close+1, sb.append(")"), res);
            sb.deleteCharAt(sb.length()-1);
        }
    }
}
