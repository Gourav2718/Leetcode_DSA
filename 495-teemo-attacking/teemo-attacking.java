class Solution {
    public int findPoisonedDuration(int[] timeSeries, int duration) {
        int count = 0;

        for(int i = 0; i < timeSeries.length - 1; i++){
            int gap = timeSeries[i + 1] - timeSeries[i];

            if(gap >= duration){
                count += duration;
            }else{
                count += gap;
            }

            
        }
        count += duration;

        return count;
    }
}