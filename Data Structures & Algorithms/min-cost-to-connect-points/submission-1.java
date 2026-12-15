class Solution {
    public int minCostConnectPoints(int[][] points) {
        if(points == null || points.length == 0) return 0;
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> Integer.compare(a[1], b[1]));
        pq.add(new int[]{0, 0});
        Set<Integer> visited = new HashSet<>();
        int minCost = 0;
        while(!pq.isEmpty()) {
            int[] ele = pq.remove();
            int node  = ele[0];
            int cost = ele[1];
            if(visited.contains(node)) continue;
            minCost += cost;
            visited.add(node);
            for(int i=0; i<points.length; ++i) {
                if(i != node && !visited.contains(i))
                    pq.add(new int[]{i, distance(points[node], points[i])});
            }
        }
        return minCost;
    }

    private int distance(int[] x1, int[] x2) {
        return Math.abs(x2[0] - x1[0]) + Math.abs(x2[1] - x1[1]);
    }
}
