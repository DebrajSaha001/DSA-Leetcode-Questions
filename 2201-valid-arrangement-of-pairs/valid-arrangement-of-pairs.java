class Solution {
    Map<Integer, List<Integer>> graph = new HashMap<>();
    List<Integer> path = new ArrayList<>();

    public int[][] validArrangement(int[][] pairs) {
        Map<Integer, Integer> indegree = new HashMap<>();
        Map<Integer, Integer> outdegree = new HashMap<>();

        // Building the graphs and calculating the degrees
        for(int pair[] : pairs) {
            int u = pair[0];
            int v = pair[1];

            graph.computeIfAbsent(u, k -> new ArrayList<>()).add(v);

            outdegree.put(u, outdegree.getOrDefault(u, 0) + 1);
            indegree.put(v, indegree.getOrDefault(v, 0) + 1);
        }

        // Finding the starting node
        int start = pairs[0][0];
        for(int node : outdegree.keySet()) {
            int out = outdegree.getOrDefault(node, 0);
            int in = indegree.getOrDefault(node, 0);

            if(out - in == 1) {
                start = node;
                break;
            }
        }

        // Running dfs
        dfs(start);

        // Reversing the path
        Collections.reverse(path);

        // Constructing the answer
        int res[][] = new int[pairs.length][2];

        for(int i = 0; i < pairs.length; i++) {
            res[i][0] = path.get(i);
            res[i][1] = path.get(i + 1);
        }

        return res;
    }

    private void dfs(int node) {
        List<Integer> neighbours = graph.get(node);
        while(neighbours != null && !neighbours.isEmpty()) {
            int next = neighbours.remove(neighbours.size() - 1);
            dfs(next);
        }

        path.add(node);
    }
}