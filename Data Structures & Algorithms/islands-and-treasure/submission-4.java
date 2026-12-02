class Solution {

    private static final int[][] DIRS = {{1,0}, {-1,0}, {0,1}, {0,-1}};

    public void islandsAndTreasure(int[][] grid) {
        // what is the size of the array?
        // test cases:
        // 1) input: [[inf,-1,inf],[inf,0,inf],[inf,-1,inf]], inplace : [[inf,-1,inf],[inf,0,inf],[inf,-1,inf]]
        // 2) input: [[inf,-1,inf],[inf,0,inf],[inf,-1,inf]], inplace : [[inf,-1,inf],[inf,0,inf],[inf,-1,inf]]
        // 3) input: [[inf,-1],[0,inf]], inplace : [[1,-1][0,1]]
        // 4) input: [[0,0],[0,0]], inplace : [[0,0][0,0]]
        // 5) input: null, inplace : null

        // solution approaches:
        // dfs: TC:O(M.N)^2, SC:O(M.N), revisit the covered cells again for the shorter distance
        // bfs: TC:O(M.N), SC:O(M.N)
        // base case
        if(grid == null || grid.length == 0 || grid[0] == null || grid[0].length == 0) return;
        // 
        Queue<int[]> queue = new LinkedList<>();
        for(int i=0; i<grid.length; ++i) {
            for(int j=0; j<grid[0].length; ++j) {
                if(grid[i][j] == 0) {
                    queue.add(new int[]{i, j, 0});
                }
            }
        }

        while(!queue.isEmpty()) {
            int[] cell = queue.remove();
            int r = cell[0];
            int c = cell[1];
            int dist = cell[2];
            for(int[] dir: DIRS) {
                int nr = r + dir[0];
                int nc = c + dir[1];
                if(nr >= 0 && nr < grid.length && nc >= 0 && nc < grid[0].length && grid[nr][nc] == Integer.MAX_VALUE) {
                    grid[nr][nc] = dist + 1;
                    queue.add(new int[]{nr, nc, dist+1});
                }
            }
        }
    }
}
