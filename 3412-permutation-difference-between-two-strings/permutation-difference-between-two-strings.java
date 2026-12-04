class Solution {
    public int findPermutationDifference(String s, String t) {
        HashMap<Character, Integer> mapS = new HashMap<>();

        for(int i = 0; i < s.length(); i++){
            mapS.put(s.charAt(i),i);
        }

        HashMap<Character, Integer> mapT = new HashMap<>();

        for(int i = 0; i < t.length(); i++){
            mapT.put(t.charAt(i),i);
        }

        int totalDiff = 0;

        for(char c : mapS.keySet()){
            totalDiff += Math.abs(mapS.get(c) - mapT.get(c));
        }

        return totalDiff;
    }
}