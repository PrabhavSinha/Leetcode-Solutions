class Solution {
    public void rotate(int[][] matrix) {
        int row = matrix.length;
        int col = matrix[0].length;

        int matrix2[][] = new int[row][col];

        for(int i = 0; i < row; i++){
            for(int j = 0; j < col; j++){
                matrix2[i][j] = matrix[i][j];
            }
        }

        int rowIn = 0;
        int colIn = 0;
        for(int j = 0; j < col; j++){
            for(int i = row - 1; i >= 0; i--){
                matrix[rowIn][colIn] = matrix2[i][j];
                colIn++;
            }
            rowIn++;
            colIn = 0;
        }
    }
}