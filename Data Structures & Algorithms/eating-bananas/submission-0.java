class Solution {
    public int minEatingSpeed(int[] piles, int h) {

        int l=1;
        int r=Arrays.stream(piles).max().getAsInt();
        int result=r;

        while (l<=r){
            int middle=(l+r)/2;

            int totalTime=0;
            for (int n:piles){
                totalTime+=Math.ceil((double) n / middle);
            }
            //IF IT TAKES TOO LONG-> GOTTA MAKE IT FASTER
            if (totalTime>h){
                l=middle+1;
            }
            //TOO QUICK-> GOTTA MAKE IT SLOWER
            else{
                result=middle;
                r=middle-1;  
            }
        }

        return result;









        
    }
}
