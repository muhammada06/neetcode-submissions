class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int ROWS=matrix.length;
        int COLS=matrix[0].length;


        //Begin by identifying a specific row
        int top=0; 
        int bottom=ROWS-1;
        int correctRow=0;

        while (top<=bottom){
            int m=(top+bottom)/2;

            if (target<matrix[m][0]){
                bottom=m-1;
            }

            else if (target>matrix[m][COLS-1]){
                top=m+1;
            }

            else{
                correctRow=m;
                break;
            }
        }

        int left=0;
        int right=COLS-1;

        while (left<=right){
            int mid=(left+right)/2;
            
            if (target==matrix[correctRow][mid]){
                return true;
            }
            else if (target>matrix[correctRow][mid]){
                left=mid+1;
            }
            else{
                right=mid-1;
            }
        }

    
        return false;
    }
}
