class Solution {
    public int maxSubarraySumCircular(int[] nums) {
        int total = nums[0];

        int currentmax = nums[0];
        int currentmin = nums[0];

        int maxval = nums[0];
        int minval = nums[0];

        for(int i=1;i<nums.length;i++){
            currentmax = Math.max(nums[i],nums[i]+currentmax);
            maxval = Math.max(maxval,currentmax);

            currentmin = Math.min(nums[i],nums[i]+currentmin);
            minval = Math.min(minval,currentmin);

            total = total+nums[i];
        }
        if(maxval < 0){
            return maxval;
        }
        return Math.max(maxval,total-minval);
    }
}