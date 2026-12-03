class Solution {
    public int lengthOfLongestSubstring(String s) {
        int n = s.length();

        int r = 0;
        int l = 0;
        int maxlen = 0;

        HashMap<Character, Integer> map = new HashMap<>();

        for(int i = 0; i < 256; i++){
            map.put((char) i, -1);
        }

        while(r < n){
            char ch = s.charAt(r);
            if(map.get(ch) != -1){
                if(map.get(ch) >= l){
                    l = map.get(ch) + 1;
                }
            }

            int len = r - l + 1;
            maxlen = Math.max(maxlen, len);
            map.put(ch, r);
            r++;
        }

        return maxlen;
    }
}