class Solution {

    int[][] dirs = {{0,1}, {0,-1},{1,0},{-1,0}};

    public int numIslands(char[][] grid) {
        // what is the size of the 2D grid?
        // is there any other value other than 1 and 0?
        // are all the rows of of equal length?
        // 
        // test cases:
        // 1) input: [[1,1,1,1], [1,1,1,1]] return 1
        // 2) input: [[1,0,1,1], [1,0,1,1]] return 2
        // 3) input: [[0,0,0,0], [0,0,0,0]] return 0
        // 4) input: [[],[]] return 0
        // 5) input: null return 0

        // solution approaches:
        // 1) dfs: TC: O(M.N), SC:O(M.N)
        // 2) bfs: TC: O(M.N), SC:O(Min(M.N))

        if(grid == null || grid.length == 0 || grid[0] == null || grid[0].length == 0) return 0;

        int res = 0;
        Queue<int[]> queue = new LinkedList<>();
        int m = grid.length;
        int n = grid[0].length;
        for(int i=0; i<m; ++i) {
            for(int j=0; j<n; ++j) {
                if(grid[i][j] == '1') {
                    queue.add(new int[]{i, j});
                    grid[i][j] = '2';
                    maskIlands(grid, queue);
                    ++res;
                }
            }
        }
        for(int i=0; i<m; ++i) {
            for(int j=0; j<n; ++j) {
                if(grid[i][j] == '2') {
                    grid[i][j] = '1';
                }
            }
        }
        return res;
    }

    private void maskIlands(char[][] grid, Queue<int[]> queue) {
        while(!queue.isEmpty()) {
            System.out.println(queue.size());
            int[] cell = queue.remove();
            int r = cell[0];
            int c = cell[1];
            for(int[] dir: dirs) {
                int nr = r + dir[0];
                int nc = c + dir[1];
                if(nr >= 0 && nr < grid.length && nc >= 0 && nc < grid[0].length && grid[nr][nc] == '1') {
                    queue.add(new int[]{nr, nc});
                    grid[nr][nc] = '2';
                }
            }
        }
    }
}
