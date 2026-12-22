class Solution {
    public int maxArea(int[] heights) {
        int totalArea=0;

        int left=0;
        int right=heights.length-1;

        while (left<right){
            int side=Math.min(heights[left],heights[right]);
            totalArea=Math.max(totalArea,side*(right-left));
            if (heights[left]<heights[right]){
                left++;
            }
            else{
                right--;
            }
        }
         
        return totalArea;





    }
}
