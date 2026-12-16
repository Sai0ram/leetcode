class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int rowNum = rowSearch(matrix, target);
        if(rowNum != -1){
            return rowBinarySearch(matrix, target, rowNum);
        }
        else{
            return false;
        }
    }
    private int rowSearch(int[][] matrix, int target){
        int low = 0;
        int high = matrix.length - 1;
        while(low <= high){
            int mid = low + (high - low)/2;
            if(matrix[mid][0] <= target && matrix[mid][matrix[0].length - 1] >= target){
                return mid;
            }
            else if(matrix[mid][0] > target){
                high = mid - 1;
            }
            else if(matrix[mid][0] < target){
                low = mid + 1;
            }
        }
        return -1;
    }
    private boolean rowBinarySearch(int[][] matrix, int target, int rowNum){
        int low = 0;
        int high = matrix[0].length - 1;
        while(low <= high){
            int mid = low + (high - low)/2;
            if(matrix[rowNum][mid] == target){
                return true;
            }
            else if(matrix[rowNum][mid] > target){
                high = mid - 1;
            }
            else{
                low = mid + 1;
            }
        }
        return false;
    }
}