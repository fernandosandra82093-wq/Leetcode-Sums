class Solution {
    public int trap(int[] height) {
        int left = 0;
        int right = height.length-1;

        int left_max = height[left];
        int right_max = height[right];

        int watertrapped = 0;

        while(left<right){
            if(left_max < right_max){
                watertrapped = watertrapped + (left_max - height[left]);
                left++;
                left_max= Math.max(left_max,height[left]);
            }
            else{
                watertrapped = watertrapped + (right_max - height[right]);
                right--;
                right_max = Math.max(right_max , height[right]);
            }
        }
        return watertrapped;
    }
}