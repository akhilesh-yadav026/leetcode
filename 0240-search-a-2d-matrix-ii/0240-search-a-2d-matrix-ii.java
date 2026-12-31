class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        if(matrix.length == 0){
            return false;
        }
        
        int row = matrix.length;
        int col = matrix[0].length;
        int start = 0;
        int end = col -1;

        while(start < row && end >= 0){
            if(matrix[start][end] == target){
                return true;
            }else if(target < matrix[start][end]){
                end = end -1;
            }else{
                start = start + 1;
            }
        }
        return false;
    }
}