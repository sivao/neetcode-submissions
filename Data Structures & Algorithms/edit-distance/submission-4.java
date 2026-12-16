class Solution {
    public int minDistance(String word1, String word2) {
        // what is the length of word1 and word2?
        // test cases:
        // input: abc, ac, output 1
        // input: abc, , output 3
        // input: abc, rxy, output 3
        // input: bc, abcz, output 2
        // solution approaches:
        // 1) dynamic programming - top down approach dfs -> O(M.N), SC: O(M.N)
        // 2) dynamic programming - bottom up approach -> O(M.N), SC: O(M.N)
        // return dfs(word1, word2, 0, 0, 0);
        return dynamic(word1, word2);
    }

    private int dynamic(String word1, String word2) {
        if(word1 == null || word2 == null) return 0;
        int m = word1.length();
        int n = word2.length();
        if(m == 0) return n;
        if(n == 0) return m;
        int[][] mem = new int[m+1][n+1];
        for(int i=0; i<m+1; ++i)
            mem[i][0] = i;
        for(int j=0; j<n+1; ++j)
            mem[0][j] = j;
        for(int i=1; i<=m; ++i) {
            for(int j=1; j<=n; ++j) {
                if(word1.charAt(i-1) == word2.charAt(j-1)) {
                    mem[i][j] = mem[i-1][j-1];
                } else {
                    mem[i][j] = Math.min(mem[i][j-1], Math.min(mem[i-1][j-1], mem[i-1][j])) + 1;
                }
            }
        }
        return mem[m][n];
    }

    private int dfs(String word1, String word2, int idx1, int idx2, int dist) {
        if(idx1 >= word1.length()) {
            return dist+(word2.length() - idx2);
        }
        if(idx2 >= word2.length()) {
            return dist+(word1.length() - idx1);
        }
        if(word1.charAt(idx1) == word2.charAt(idx2))
            return dfs(word1, word2, idx1+1, idx2+1, dist);
        else {
            int insert = dfs(word1, word2, idx1, idx2+1, dist+1);
            int remove = dfs(word1, word2, idx1+1, idx2, dist+1);
            int replace = dfs(word1, word2, idx1+1, idx2+1, dist+1);
            return Math.min(insert, Math.min(remove, replace));
        }
    }
}
