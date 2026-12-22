class Solution {
    public boolean validTree(int n, int[][] edges) {
        // what is the size of n?
        // the no of edges should be n-1
        // edge cases:
        // 1) input: n=5, [[0,1],[0,2],[0,3],[1,4]], output = true;
        // 2) input: n=5, [[0,1],[0,2],[0,3]], output = true;
        // 3) input: n=5, [[0,1],[0,2],[0,3],[1,4],[3,4]], output = false;
        // 4) input: n=1, [], output = false;
        // solution approaches:
        // 1) dfs: TC: O(V+E), SC: O(V)
        // 2) union find: TC: O(V+E.alpha(V)), SC: O(V)
        if (n <= 0 || edges == null || edges.length != n - 1) {
            return false;
        }
        if (n == 1) {
            return true;
        }
        Map<Integer, List<Integer>> adj = new HashMap<>();
        // E
        for(int[] edge: edges) {
            adj.computeIfAbsent(edge[0], e -> new ArrayList<>()).add(edge[1]);
            adj.computeIfAbsent(edge[1], e -> new ArrayList<>()).add(edge[0]);
        }
        // Set<Integer> visited = new HashSet<>();
        // if(cycleDet(0, adj, -1, visited)) return false;
        // return visited.size() == n;

        boolean[] visited = new boolean[n];
        Stack<Integer> stack = new Stack<>();
        stack.push(0);
        visited[0] = true;
        int visitedCount = 1;
        while(!stack.isEmpty()) {
            int node = stack.pop();
            if(adj.containsKey(node)) {
                for(int nei: adj.get(node)) {
                    if(!visited[nei]) {
                        visited[nei] = true;
                        ++visitedCount;
                        stack.push(nei);
                    }
                }
            }
        }
        return visitedCount == n;
    }

    private boolean cycleDet(int node, Map<Integer, List<Integer>> adj, int parent, Set<Integer> visited) {
        if(visited.contains(node)) return true;
        visited.add(node);
        List<Integer> neighbors = adj.get(node);
        if(neighbors == null) return false;
        for(int nei: neighbors) {
            if(nei == parent) continue;
            if(cycleDet(nei, adj, node, visited)) return true;
        }
        return false;
    }
}
