class Solution {
    public void merge(int[] nums1, int m, int[] nums2, int n) {
        int move = 0;
        for(int i=m;i<(m+n);i++){
                nums1[i] = nums2[move];
                move++;
        }
        for(int i =0;i<(m+n)-1;i++){
            int min = i;
            for(int j=i+1;j<(m+n);j++){
                if(nums1[j] < nums1[min]){
                    min = j;
                }
            }
            int temp = nums1[i];
            nums1[i] = nums1[min];
            nums1[min] = temp;
        }
    }
}