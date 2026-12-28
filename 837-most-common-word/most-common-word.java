class Solution {
    public String mostCommonWord(String paragraph, String[] banned) {
        Set<String> bannedSet = new HashSet<>(Arrays.asList(banned));
        Map<String, Integer> freq = new HashMap<>();

        StringBuilder word = new StringBuilder();
        String bestWord = "";
        int maxCount = 0;

        for (int i = 0; i <= paragraph.length(); i++) {
            char ch = (i < paragraph.length()) ? paragraph.charAt(i) : ' ';

            if (Character.isLetter(ch)) {
                word.append(Character.toLowerCase(ch));
            } else if (word.length() > 0) {
                String candidate = word.toString();
                word.setLength(0);

                if (!bannedSet.contains(candidate)) {
                    int count = freq.getOrDefault(candidate, 0) + 1;
                    freq.put(candidate, count);
                    if (count > maxCount) {
                        maxCount = count;
                        bestWord = candidate;
                    }
                }
            }
        }

        return bestWord;
    }
}