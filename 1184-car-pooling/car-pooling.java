class Solution {
    public boolean carPooling(int[][] trips, int capacity) {
        if(trips.length == 0){
            return true;
        }
        int[] ans = new int[1001];
        for(int i = 0; i < trips.length; i++){
            int passengers = trips[i][0];
            int from = trips[i][1];
            int to = trips[i][2];

            ans[from] += passengers;
            ans[to] -= passengers;
        }

        int current = 0;
        for(int i = 0; i < 1001; i++){
            current += ans[i];
            if(current > capacity){
                return false;
            }
        }

        return true;
    }
}