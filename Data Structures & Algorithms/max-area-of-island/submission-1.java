class Solution {
    public int maxAreaOfIsland(int[][] grid) {
        // what is the max size of the 2D grid?
        // are all the columns of equal length?
        // 
        // test cases:
        // input: [[1,0],[0,1],[0,1]], output: 2
        // input: [[0,1]], output: 1
        // input: [[0,0]], output: 0
        // input: null, output: 0

        // solution approaches:
        // dfs: TC: O(M.N), SC: O(M.N)
        // bfs: TC: O(M.N), SC: O(MIN(M,N))

        if(grid == null || grid.length == 0 || grid[0] == null || grid[0].length ==0) return 0;
        boolean[][] used = new boolean[grid.length][grid[0].length];
        int res = 0;
        for(int i=0; i<grid.length; ++i) {
            for(int j=0; j<grid[0].length; ++j) {
                if(grid[i][j] == 1 && !used[i][j]) {
                    int area = dfs(grid, used, i, j);
                    res = Math.max(res, area);
                }
            }
        }
        return res;
    }

    private int dfs(int[][] grid, boolean[][] used, int r, int c) {
        if(r < 0 || r >= grid.length || c < 0 || c >= grid[0].length) return 0;
        if(grid[r][c] == 0 || used[r][c]) return 0;
        used[r][c] = true;
        return 1
            + dfs(grid, used, r+1, c) 
            + dfs(grid, used, r-1, c)
            + dfs(grid, used, r, c+1)
            + dfs(grid, used, r, c-1);
    }
}
