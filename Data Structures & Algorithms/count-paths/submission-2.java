class Solution {
    public int uniquePaths(int m, int n) {
        // what is the range of m and n, if m and n are below 100 then this can be solved with dfs
        // test cases: 
        // input: m = 1, n = 1; output = 1
        // input: m = 1, n = 4; output = 1
        // input: m = 4, n = 1; output = 1
        // input: m = 2, n = 2; output = 2
        // input: m = 0, n = 0; output = 0
        // solution approaches:
        // dfs; TC: O(2^MN), SC: O(M.N)
        // dfs with mem; TC: O(M.N), SC: O(M.N)
        // dynamic; TC: O(M.N), SC: O(M.N)
        // return dynamic(m, n);
        // return dfs(m, n);
        int[][] mem = new int[m+1][n+1];
        return dfsWithMem(m, n, mem);
    }

    private int dfs(int m, int n) {
        if(m == 1 || n == 1) return 1;
        return dfs(m-1,n) + dfs(m, n-1);
    }

    private int dfsWithMem(int m, int n, int[][] mem) {
        if(m == 1 || n == 1) return 1;
        if(mem[m][n] != 0) return mem[m][n];
        mem[m][n] = dfsWithMem(m-1,n, mem) + dfsWithMem(m, n-1, mem);
        return mem[m][n];
    }

    private int dynamic(int m, int n) {
        if(m == 0 || n == 0) return 0;
        int[][] mem = new int[m][n];
        for(int i=0; i<m; i++) mem[i][0] = 1;
        for(int j=0; j<n; j++) mem[0][j] = 1;
        for(int i=1;i<m; ++i) {
            for(int j=1;j<n; ++j) {
                mem[i][j] = mem[i-1][j] + mem[i][j-1];
            }    
        }
        return mem[m-1][n-1];
    }
}
