class Solution {
    public int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> look = new HashMap<>();
        for(int i=0; i< nums.length; i++){
            int comple = target - nums[i];
            if(look.containsKey(comple)){
                int ans [] = {look.get(comple),i};
                return ans;
            }
            look.put(nums[i], i);
        }
        return new int [] {-1 , -1};
    }
}
