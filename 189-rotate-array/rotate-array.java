class Solution {
    public void rotate(int[] nums, int k) {
        // for(int i = 0; i < k; i++){
        //     for(int j = 0; j < nums.length; j++){
        //         int temp = nums[j];
        //         nums[j] = nums[nums.length - 1];
        //         nums[nums.length - 1] = temp;
        //     }
        // }

        int n = nums.length;
        k = k % n;

        reverse(nums, 0, n - 1);
        reverse(nums, 0, k - 1);
        reverse(nums, k, n - 1);
    }

    public void reverse(int[] nums, int start, int end){
        while(start < end){
            int temp = nums[start];
            nums[start] = nums[end];
            nums[end] = temp;
            start++;
            end--;
        }
        
    }
}