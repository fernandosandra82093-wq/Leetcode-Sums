class Solution {
    public void nextPermutation(int[] nums) {
       int i = nums.length-2;

       while(i >= 0 && nums[i] >= nums[i+1]){
        i--;
       } 

       if ( i>=0){
        int j = nums.length -1;

        while(j>=0 && nums[i] >= nums[j]){
            j--;
        }

        swap(nums,i,j);
       }
       reverse(nums,i+1,nums.length-1);
    }

    private void swap(int nums[],int i , int j){
        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    }

    private void reverse(int nums[] , int left , int right){
        while(left < right){
            int t = nums[left];
            nums[left] = nums[right];
            nums[right] = t;

            left++;
            right--;
        }
    }
}