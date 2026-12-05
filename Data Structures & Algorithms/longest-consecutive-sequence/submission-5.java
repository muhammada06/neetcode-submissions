class Solution {
    public int longestConsecutive(int[] nums) {

        //Move all the numbers into a hashmap

        HashSet<Integer> numbers=new HashSet<>();

        for (int x=0;x<nums.length;x++){
            numbers.add(nums[x]);
        }
        int largest_sequence=0;
        

        //Iterate through hashset
        for (int n:numbers){
            if (!numbers.contains(n-1)){
                int temp=1;
                while(numbers.contains(n+temp)){
                    temp++;
                }
                largest_sequence=Math.max(largest_sequence,temp);
            }

        }

        return largest_sequence;







        
    }
}
