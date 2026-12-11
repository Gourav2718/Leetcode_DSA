class Solution {
    public String reverseVowels(String s) {
        Stack<Character> st = new Stack<>();
        String vowels = "aeiouAEIOU";

        for(int i = 0; i < s.length(); i++){
            char ch = s.charAt(i);
            if(vowels.indexOf(ch) != -1){
                st.push(ch);
            }
        }

        StringBuilder sb = new StringBuilder();

        for(int i = 0; i < s.length(); i++){
            char ch = s.charAt(i);
            if(vowels.indexOf(ch) != -1){
                sb.append(st.pop());
            }else{
                sb.append(ch);
            }
        }

        return sb.toString();
    }
}