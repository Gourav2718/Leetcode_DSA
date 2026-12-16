class Solution {
    public List<List<Integer>> generate(int numRows) {
        List<List<Integer>> ans = new ArrayList<>();

        for (int i = 0; i < numRows; i++) {
            List<Integer> row = new ArrayList<>();

            // har row ka pehla number 1
            row.add(1);

            // beech wale number, i=0 aur i=1 pe ye loop nahi chalega
            if (i > 1) {
                List<Integer> prev = ans.get(i - 1);
                for (int j = 1; j < i; j++) {
                    int sum = prev.get(j - 1) + prev.get(j);
                    row.add(sum);
                }
            }

            // har row ka last number 1, pehli row ko chhod ke
            if (i > 0) {
                row.add(1);
            }

            ans.add(row);
        }

        return ans;
    }
}