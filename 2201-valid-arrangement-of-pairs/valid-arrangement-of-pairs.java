class Solution {
    public int[][] validArrangement(int[][] pairs) {
        Map<Integer, Deque<Integer>> graph = new HashMap<>();
        Map<Integer, Integer> degree = new HashMap<>();

        for(int[] p : pairs){
            int u = p[0];
            int v = p[1];

            graph.putIfAbsent(u, new ArrayDeque<>());
            graph.get(u).push(v);

            degree.put(u, degree.getOrDefault(u, 0) + 1);
            degree.put(v, degree.getOrDefault(v, 0) - 1);
        }

        int start = pairs[0][0];

        for(Map.Entry<Integer, Integer> e : degree.entrySet()){
            if(e.getValue() == 1){
                start = e.getKey();
                break;
            }
        }

        List<Integer> path = new ArrayList();
        dfs(start, graph, path);

        Collections.reverse(path);

        int[][] ans = new int[pairs.length][2];
        for (int i = 0; i < path.size() - 1; i++) {
            ans[i][0] = path.get(i);
            ans[i][1] = path.get(i + 1);
        }
        return ans;
    }

    public void dfs(int node, Map<Integer, Deque<Integer>> graph, List<Integer> path){
        Deque<Integer> neighbours = graph.get(node);
        while (neighbours != null && !neighbours.isEmpty()) {
            int next = neighbours.pop();
            dfs(next, graph, path);
        }
        path.add(node);
    }
}