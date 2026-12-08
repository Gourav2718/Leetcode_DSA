class Solution {
    public boolean canJump(int[] nums) {
        int IndeMax = 0;
        for(int i = 0; i < nums.length; i++){
            if(i > IndeMax){
                return false;
            }

            IndeMax = Math.max(IndeMax, nums[i] + i);
        }

        return true;
    }
}