class Solution {
    public void setZeroes(int[][] matrix) {
        int rows = matrix.length;
        int col = matrix[0].length;
        int matrix2[][] = new int[rows][col];

        for(int i = 0; i < rows; i++){
            for(int j = 0; j < col; j++){
                matrix2[i][j] = matrix[i][j];
            }
        }

        for(int i = 0; i < rows; i++){
            for(int j = 0; j < col; j++){
                if(matrix2[i][j] == 0){
                    for(int cl = 0; cl < col; cl++){
                        matrix[i][cl] = 0;
                    }
                    for(int r = 0; r < rows; r++){
                        matrix[r][j] = 0;
                    }
                }
            }
        }
    }
}