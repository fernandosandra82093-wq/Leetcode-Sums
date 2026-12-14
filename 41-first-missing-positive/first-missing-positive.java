class Solution {
    public int firstMissingPositive(int[] nums) {
        Set<Integer> result = new HashSet<>();

        for(int i=0;i<nums.length;i++){
            result.add(nums[i]);
        } 

        for(int i=1;i<=nums.length+1;i++){
            if(!result.contains(i)){
                return i;
            }
        }
        return -1;
    }
}