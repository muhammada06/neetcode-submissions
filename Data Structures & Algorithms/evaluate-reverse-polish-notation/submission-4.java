class Solution {
    public int evalRPN(String[] tokens) {
        ArrayDeque<Integer> nums=new ArrayDeque<>();

        for (int x=0;x<tokens.length;x++){
            if (tokens[x].equals("+")){
                nums.push(nums.pop()+nums.pop());
            }

            else if (tokens[x].equals("-")){
                int removed=nums.pop();
                nums.push(nums.pop()-removed);
            }

            else if (tokens[x].equals("*")){
                nums.push(nums.pop()*nums.pop());
            }

            else if (tokens[x].equals("/")){
                int removed=nums.pop();
                nums.push(nums.pop()/removed);
            }

            else{
                nums.push(Integer.parseInt(tokens[x]));
            }

        }

        return nums.pop();








        
    }
}
