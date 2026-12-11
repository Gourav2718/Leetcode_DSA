class Solution {
    public int maxScore(int[] cardPoints, int k) {
        int leftSum = 0;
        int maxSum = 0;
        for(int i = 0; i < k; i++){
            leftSum += cardPoints[i];
        }
        maxSum = leftSum;

        int rightSum = 0;
        int left = k - 1;
        int right = cardPoints.length - 1;
        
        for(int i = left; i >= 0; i--){
            leftSum -= cardPoints[i];
            rightSum += cardPoints[right];
            right--;

            maxSum = Math.max(maxSum, leftSum + rightSum);
        }

        return maxSum;
    }
}