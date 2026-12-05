class Solution {
    public String resultingString(String s) {
        Stack<Character> st = new Stack<>();

        for(char ch : s.toCharArray()){
            if(!st.isEmpty()){
                char top = st.peek();
                int diff = Math.abs(top - ch);

                if(diff == 1 || diff == 25){
                    st.pop();
                    continue;
                }
            }

            st.push(ch);
        }

        StringBuilder str = new StringBuilder();
        for(char c : st){
            str.append(c);
        }

        return str.toString();
    }
}