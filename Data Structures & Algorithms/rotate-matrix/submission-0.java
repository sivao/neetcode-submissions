class Solution {
    public void rotate(int[][] matrix) {
        // 1,2     ->    2 1       3  1
        // 3,4           4 3   ->  4  2

        // 1,2,3     ->    3 2 1       7 4 1
        // 4,5,6           6 5 4 ->    8 5 2  
        // 7,8,9           9 8 7       9 6 3

        // flip the matrix along middle line
        // swap along forward diagonal
        // TC: O(N^2), SC: O(1)

        if(matrix == null || matrix.length == 0 || matrix[0] == null || matrix[0].length == 0) return;

        int rows = matrix.length;
        int cols = matrix[0].length;

        for(int i=0; i < rows; ++i) {
            for(int j=0; j < cols/2; ++j) {
                int temp = matrix[i][cols-1-j];
                matrix[i][cols-1-j] = matrix[i][j];
                matrix[i][j] = temp;
            }
        }

        for(int i=0; i < rows; ++i) {
            for(int j=0; j < cols-1-i; ++j) {
                int temp = matrix[rows-1-j][cols-1-i];
                matrix[rows-1-j][cols-1-i] = matrix[i][j];
                matrix[i][j] = temp;
            }
        }
    }
}
