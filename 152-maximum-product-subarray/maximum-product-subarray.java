class Solution {
    public int maxProduct(int[] nums) {
        int current_val = nums[0];
        int min_val = nums[0];
        int res  = nums[0];

        for(int i=1;i<nums.length;i++){

            if(nums[i] < 0){
                int temp = current_val;
                current_val = min_val;
                min_val = temp;
            }
            current_val = Math.max(nums[i],(nums[i]*current_val));
            min_val = Math.min(nums[i],(nums[i] * min_val));
            res = Math.max(current_val,res);
        }
        return res;
    }
}