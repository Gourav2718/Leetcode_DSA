class Solution {
    public void moveZeroes(int[] nums) {
        // int start = 0;
        // int end = 0;

        // while(end < nums.length){
        //     if(nums[end] != 0){
        //         int temp = nums[start];
        //         nums[start] = nums[end];
        //         nums[end] = temp;

        //         start++;
        //     }
        //     end++;
            
        // }


        int left = 0;

        for(int right = 0; right < nums.length; right++){
            if(nums[right] != 0){
                int temp = nums[left];
                nums[left] = nums[right];
                nums[right] = temp;

                left++;
            }
        }

    }
}