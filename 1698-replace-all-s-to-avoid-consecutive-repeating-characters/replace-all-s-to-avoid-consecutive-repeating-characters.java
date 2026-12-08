class Solution {
    public String modifyString(String s) {
        char[] ans = s.toCharArray();

        for(int i = 0; i < ans.length; i++){
            if(ans[i] == '?'){

                char left = 0;
                if(i > 0){
                    left = ans[i - 1];
                }

                char right = 0;
                if(i < ans.length - 1){
                    right = ans[i + 1];
                }

                for(char c = 'a'; c <= 'c'; c++){
                    if(c != left && c != right){
                        ans[i] = c;
                        break;
                    }
                }
            }
        }

        return new String(ans);
    }
}