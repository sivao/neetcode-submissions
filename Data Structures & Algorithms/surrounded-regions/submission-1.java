class Solution {
    public void solve(char[][] board) {
        if(board == null || board.length == 0 || board[0] == null || board[0].length == 0) return;
        for(int i=0; i<board.length; ++i) {
            for(int j=0; j<board[0].length; ++j) {
                if((i==0 || i == board.length-1 || j==0 || j == board[0].length-1) && board[i][j] == 'O') {
                    dfs(board, i, j);
                }
            }
        }

        for(int i=0; i<board.length; ++i) {
            for(int j=0; j<board[0].length; ++j) {
                if(board[i][j] == 'O') {
                    board[i][j] = 'X';
                }
                if(board[i][j] == '1') {
                    board[i][j] = 'O';
                }
            }
        }
    }

    private void dfs(char[][] board, int r, int c) {
        if(r < 0 || r >= board.length || c <0 || c >= board[0].length) return;
        if(board[r][c] != 'O') return;
        board[r][c] = '1';
        dfs(board, r+1, c);
        dfs(board, r-1, c);
        dfs(board, r, c+1);
        dfs(board, r, c-1);
    }
}
