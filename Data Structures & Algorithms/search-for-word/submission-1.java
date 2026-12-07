class Solution {

    private static final int[][] DIRS = {{1,0}, {-1,0}, {0,1}, {0,-1}};

    public boolean exist(char[][] board, String word) {
        if(word == null || word.length() == 0) return true;
        int m = board.length;
        int n = board[0].length;
        for(int i=0; i<m; ++i) {
            for(int j=0; j<n; ++j) {
                if(board[i][j] == word.charAt(0)) {
                    if(dfs(board, word, 0, i, j)) return true;
                }
            }
        }
        return false;
    }

    private boolean dfs(char[][] board, String word, int idx, int r, int c) {
        if(r <0 || c<0 || r >= board.length || c >= board[0].length) return false;
        if(board[r][c] != word.charAt(idx)) return false;

        if(idx == word.length()-1) return true;
        char temp = board[r][c];
        board[r][c] = '#';
        boolean exists = dfs(board, word, idx+1, r+1, c)
                || dfs(board, word, idx+1, r-1, c) 
                || dfs(board, word, idx+1, r, c+1) 
                || dfs(board, word, idx+1, r, c-1);
        board[r][c] = temp;
        return exists;
    }

    private boolean bfs(char[][] board, String word) {
        if(word == null || word.length() == 0) return true;
        LinkedList<int[]> queue = new LinkedList<>();
        int m = board.length;
        int n = board[0].length;
        for(int i=0; i<m; ++i) {
            for(int j=0; j<n; ++j) {
                if(board[i][j] == word.charAt(0)) {
                    boolean[][] visited = new boolean[m][n];
                    queue.add(new int[]{i, j, 0});
                    visited[i][j] = true;
                    if(isExist(queue, word, board, visited)) return true;
                }
            }
        }
        return false;
    }

    private boolean isExist(LinkedList<int[]> queue, String word, char[][] board, boolean[][] visited) {
        while(!queue.isEmpty()) {
            int[] pos = queue.remove();
            int r = pos[0];
            int c = pos[0];
            int wordLength = pos[0];
            if(wordLength == word.length()-1) return true;
            for(int[] dir: DIRS) {
                int nr = r + dir[0];
                int nc = c + dir[1];
                if(nr >= 0 && nr < board.length && nc >=0 && nc < board[0].length && !visited[nr][nc] && board[nr][nc] == word.charAt(wordLength+1)) {
                    visited[nr][nc] = true;
                    queue.add(new int[]{nr, nc, wordLength+1});
                }
            }
        }
        return false;
    }
}
