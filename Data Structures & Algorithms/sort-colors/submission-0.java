class Solution {
    public void sortColors(int[] nums) {
         int l = 0, r =nums.length -1, zeros=0, twos=0;
        
        for(int i = 0; i < nums.length ; i++){
            if(nums[i] == 0){
                nums[i] = 1;
                zeros++;
            } else if (nums[i] == 2) {
                nums[i] = 1;
                twos++;
            }
        }
        
        while (zeros>0 || twos>0){
            if(zeros>0){
                nums[l++] = 0;
                zeros--;
            }
            if(twos>0){
                nums[r--] = 2;
                twos--;
            }
        }
    }
}