class Solution {
    public String replaceDigits(String s) {
        char[] arr = s.toCharArray();

        for (int i = 1; i < arr.length; i += 2) {
            char prev = arr[i - 1];
            int digit = arr[i] - '0';
            arr[i] = (char) (prev + digit);
        }

        return new String(arr);
    }
}