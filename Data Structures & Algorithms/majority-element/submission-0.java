class Solution {
    public int majorityElement(int[] nums) {
         int vist = nums[0];
        int count = 0;
        for ( int i : nums ) {
            if (vist == i) {
                count++;
            } else {
                count--;
            }
            if(count == 0){
                vist = i;
                count = 1;
            }
        }
        return vist;
    }
}