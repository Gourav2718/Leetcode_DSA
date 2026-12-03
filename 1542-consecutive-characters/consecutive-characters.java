class Solution {
    public int maxPower(String s) {
        int maxchar = 1;
        int currchar = 1;
        for(int i = 1; i < s.length(); i++){
            if(s.charAt(i) == s.charAt(i - 1)){
                currchar++;
                maxchar = Math.max(currchar, maxchar);
            }
            else{
                currchar = 1;
            }

        }

        return maxchar;
    }
}