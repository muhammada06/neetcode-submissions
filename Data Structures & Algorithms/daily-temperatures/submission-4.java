class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        int result[]=new int[temperatures.length];
        Deque<int[]> stack = new ArrayDeque<>();

        for (int x=0;x<temperatures.length;x++){
            int temp=temperatures[x];

            while (!stack.isEmpty() && temp>stack.peek()[0]){
                result[stack.peek()[1]]= x-stack.peek()[1];
                stack.pop();

            }

            stack.push(new int[]{temp,x});
        }

        return result;
    






        
    }
}
