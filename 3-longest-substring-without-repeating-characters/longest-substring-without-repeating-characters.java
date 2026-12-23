class Solution {
    public int lengthOfLongestSubstring(String s) {
        Set<Character> result = new HashSet<>();

        int left = 0;
        int maxlength = 0;

        for(int i=0;i<s.length();i++){
            char currentchar = s.charAt(i);

            while(result.contains(currentchar)){
                result.remove(s.charAt(left));
                left++;
            }

            result.add(currentchar);
            maxlength = Math.max(maxlength,i-left+1);
        }
        return maxlength;
    }
}