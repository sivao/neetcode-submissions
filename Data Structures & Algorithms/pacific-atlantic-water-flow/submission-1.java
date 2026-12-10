class Solution {
    int[][] DIRS = {{1,0}, {-1,0}, {0,1}, {0,-1}};
    public List<List<Integer>> pacificAtlantic(int[][] heights) {
        // TC: O((MN)^2), SC: O((M+N)* M* N)
        List<List<Integer>> res = new ArrayList<>();
        if(heights == null || heights.length == 0 || heights[0] == null || heights.length == 0) return res;
        boolean[][] pacific = new boolean[heights.length][heights[0].length];
        boolean[][] atlantic = new boolean[heights.length][heights[0].length];
        for(int i=0; i<heights.length; ++i) {// first col
            flow(heights, i, 0, pacific);
        }
        for(int i=0; i<heights.length; ++i) { //last col
            flow(heights, i, heights[0].length-1, atlantic); 
        }
        for(int j=0; j<heights[0].length; ++j) { // first row
            flow(heights, 0, j, pacific);
        }
        for(int j=0; j<heights[0].length; ++j) {//last row
            flow(heights, heights.length-1, j, atlantic);
        }
        for(int i=0; i<heights.length; ++i) {
            for(int j=0; j<heights[0].length; ++j) {
                if(pacific[i][j] && atlantic[i][j]) {
                    List<Integer> cell = new ArrayList<>(2);
                    cell.add(i);
                    cell.add(j);
                    res.add(cell);
                }
            }
        }
        return res;
    }
    // 

    private void flow(int[][] heights, int i, int j, boolean[][] ocean) {
        LinkedList<int[]> queue = new LinkedList<>();
        queue.add(new int[]{i, j});
        ocean[i][j] = true;
        while(!queue.isEmpty()) {
            int[] cell = queue.remove();
            int row = cell[0];
            int col = cell[1];
            for(int[] dir: DIRS) {
                int nr = row + dir[0];
                int nc = col + dir[1];
                if(nr >= 0 &&  nr < heights.length && nc >= 0 &&  nc < heights[0].length  && heights[row][col] <= heights[nr][nc]  && !ocean[nr][nc]) {
                    queue.add(new int[]{nr, nc});
                    ocean[nr][nc] = true;
                }
            }
        }
    }
}
