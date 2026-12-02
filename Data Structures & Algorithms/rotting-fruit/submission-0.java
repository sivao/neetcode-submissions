class Solution {

    private static final int[][] DIRS = {{1,0},{-1,0},{0,1},{0,-1}};

    public int orangesRotting(int[][] grid) {
        // what is the size of the 2D array?
        // test cases:
        // input: [[1,0,0],[0,0,2]] return -1
        // input: [[1,0,0],[0,1,2]] return 1
        // input: [[1,0,1],[0,1,2]] return 1
        // input: [[1,0,1],[1,1,2]] return 3
        // input: null return -1
        // input: [[][]] return -1

        // solution approaches:
        // bfs: TC: O(M.N), SC:O(M.N)

        if(grid == null || grid.length == 0 || grid[0] == null || grid[0].length == 0) return 0;

        Queue<int[]> queue = new LinkedList<>();
        for(int i=0; i<grid.length; ++i) {
            for(int j=0; j<grid[0].length; ++j) {
                if(grid[i][j] == 2) {
                    queue.add(new int[]{i, j, 0});
                }
            }
        }

        int mins = 0;
        while(!queue.isEmpty()) {
            int[] cell = queue.remove();
            int r = cell[0];
            int c = cell[1];
            int min = cell[2];
            mins = Math.max(mins, min);
            for(int[] dir: DIRS) {
                int nr = r+dir[0];
                int nc = c+dir[1];
                if(nr >= 0 && nr < grid.length && nc >= 0 && nc < grid[0].length && grid[nr][nc] == 1) {
                    queue.add(new int[]{nr, nc, min+1});
                    grid[nr][nc] = 2;
                }
            }
        }
        
        for(int i=0; i<grid.length; ++i) {
            for(int j=0; j<grid[0].length; ++j) {
                if(grid[i][j] == 1) {
                    return -1;
                }
            }
        }
        return mins;
    }
}
