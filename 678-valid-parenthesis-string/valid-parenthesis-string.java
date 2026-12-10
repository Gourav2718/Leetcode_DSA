class Solution {
    public boolean checkValidString(String s) {
        int low = 0;  // minimum open brackets
        int high = 0; // maximum open brackets

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);

            if (ch == '(') {
                low++;
                high++;
            } else if (ch == ')') {
                low--;
                high--;
            } else { // ch == '*'
                low--; // * ko ')' maan lo
                high++; // * ko '(' maan lo
            }

            // high negative matlab ')' bahut zyada ho gaye
            if (high < 0) {
                return false;
            }

            // low negative nahi ho sakta, * ko empty maan lo
            low = Math.max(low, 0);
        }

        // end me low 0 hai to saare '(' band ho sakte hain
        return low == 0;
    }
}