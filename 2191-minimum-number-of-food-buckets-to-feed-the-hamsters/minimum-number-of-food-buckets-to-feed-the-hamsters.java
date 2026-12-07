class Solution {
    public int minimumBuckets(String hamsters) {
        int n = hamsters.length();
        char[] arr = hamsters.toCharArray();
        int buckets = 0;

        for(int i = 0; i < n; i++){
            if(arr[i] != 'H'){
                continue;
            }

            boolean leftFed = (i - 1 >= 0 && arr[i - 1] == 'B');
            boolean rightFed = (i + 1 < 0 && arr[i + 1] == 'B');

            if(leftFed || rightFed){
                continue;
            }

            if(i + 1 < n && arr[i + 1] == '.'){
                arr[i + 1] = 'B';
                buckets ++;
                i++;
            }else if(i - 1 >= 0 && arr[i - 1] == '.'){
                arr[i - 1] = 'B';
                buckets ++;
            }else{
                return -1;
            }
        }

        return buckets;
        
    }
}