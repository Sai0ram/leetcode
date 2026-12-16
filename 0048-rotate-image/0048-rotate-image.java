class Solution {
    public void rotate(int[][] matrix) {
        int n = matrix.length;
        for(int i = 0; i < (n + 1)/2; i++){
            for(int j = 0; j < n / 2; j++){
                int temp = matrix[n - j - 1][i]; //temp = bottom left
                matrix[n - j - 1][i] = matrix[n - i - 1][n - j - 1];//bottom left = bottom right
                matrix[n - i - 1][n - j - 1] = matrix[j][n - i - 1];//bottom right = top right
                matrix[j][n - i - 1] = matrix[i][j];//top right = top left
                matrix[i][j] = temp;
            }
        }
    }
}