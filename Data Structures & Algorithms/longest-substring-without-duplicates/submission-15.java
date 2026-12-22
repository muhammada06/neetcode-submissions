class Solution {
    public int lengthOfLongestSubstring(String s) {
        HashSet<Character> chars =new HashSet<>();
        int startingIndex=0;
        int maxLength=0;
 
        for (int x=0;x<s.length();x++){
            //Assume everythings normal
            if (!chars.contains(s.charAt(x))){
                chars.add(s.charAt(x));
            }

            else{
                while (s.charAt(startingIndex)!=s.charAt(x)){
                    chars.remove(s.charAt(startingIndex));
                    startingIndex++;
                }
                chars.remove(s.charAt(startingIndex));
                startingIndex++;
                chars.add(s.charAt(x));
            }
            //MAKES SURE MAX LENGTH UPDATED EVERYTIME
            maxLength=Math.max(maxLength,x-startingIndex+1);
        }

return maxLength;

    }
}
