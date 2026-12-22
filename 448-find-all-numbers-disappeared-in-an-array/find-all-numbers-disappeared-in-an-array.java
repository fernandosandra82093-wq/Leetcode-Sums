class Solution {
    public List<Integer> findDisappearedNumbers(int[] nums) {
        Set<Integer> result = new HashSet<>();
        List<Integer> ans = new ArrayList<>();

        for(int num:nums){
            result.add(num);
        }

        for(int i=1;i<nums.length+1;i++){
            if(!result.contains(i)){
                ans.add(i);
            }
        }
        return ans;
    }
}