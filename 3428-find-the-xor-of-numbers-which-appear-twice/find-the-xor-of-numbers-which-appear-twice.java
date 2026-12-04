class Solution {
    public int duplicateNumbersXOR(int[] nums) {
        boolean[] seen = new boolean[52];

        int count = 0;
        for(int i = 0; i < nums.length; i++){
            if(seen[nums[i]]){
                count ^= nums[i];
            }else{
                seen[nums[i]] = true;
            }
        }

        return count;
    }
}