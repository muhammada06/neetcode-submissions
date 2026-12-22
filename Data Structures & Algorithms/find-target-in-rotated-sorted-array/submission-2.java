class Solution {
    public int search(int[] nums, int target) {

        //FIRST UP-> FINDING THE PIVOT (MIN VALUE INDEX)

        int left=0;
        int right=nums.length-1;
        int middle;

        while (left<right){
            middle=(left+right)/2;

            if (nums[middle]>=nums[right]){
                left=middle+1;
            }
            else{
                right=middle;
            }
        }

        int pivot=left;
        left=0;
        right=nums.length-1;

        if (target==nums[pivot]){
            return pivot;
        }

        else if (target>nums[pivot] && target<=nums[right]){
            left=pivot+1;
        }

        else{
            right=pivot-1;
        }

        while (left<=right){
            middle=(left+right)/2;
            if (nums[middle]==target){
                return middle;
            }
            else if (nums[middle]>target){
                right=middle-1;
            }
            else{
                left=middle+1;
            }
        }



return -1;
     



    }
}
