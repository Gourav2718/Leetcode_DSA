class Solution {
    public int[] intersection(int[] nums1, int[] nums2) {
        HashSet<Integer> set1 = new HashSet<>();

        for(int num1 : nums1){
            set1.add(num1);
        }

        HashSet<Integer> ansSet = new HashSet<>();
        for(int num2 : nums2){
            if(set1.contains(num2)){
                ansSet.add(num2);
            }
        }

        int[] ans = new int[ansSet.size()];
        int i = 0;
        for(int value : ansSet){
            ans[i] = value;
            i++;
        }

        return ans;
    }
}