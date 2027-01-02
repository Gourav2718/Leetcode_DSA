class Solution {
    public int secondHighest(String s) {
        HashSet<Integer> set = new HashSet<>();

        for(char ch : s.toCharArray()){
            if(Character.isDigit(ch)){
                set.add(ch - '0');
            }
        }

        if(set.size() < 2) return -1;

        int first = -1;
        int second = -1;

        for(int i : set){
            if(i > first){
                second = first;
                first = i;
            }else if(i > second){
                second = i;
            }
        }

        return second;
    }
}