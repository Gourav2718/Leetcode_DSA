class Solution {
    public int removeDuplicates(int[] nums) {
        int uniqueIndex = 0;

        for(int current : nums){
            if(uniqueIndex == 0 || current != nums[uniqueIndex - 1]){
                nums[uniqueIndex] = current;
                uniqueIndex ++;
            }
        }

        return uniqueIndex;
    }
}