class Solution {
    public int networkDelayTime(int[][] times, int n, int k) {
        //TC: O(V+E), SC:O(E)
        if(times == null || k > n) return -1;
        Map<Integer, List<int[]>> adjList = new HashMap<>();
        for(int i=0; i<times.length; ++i) {
            adjList.computeIfAbsent(times[i][0], e -> new ArrayList<>()).add(new int[]{times[i][1], times[i][2]});
        }
        int networkDelay = 0;
        Set<Integer> visited = new HashSet<>();
        PriorityQueue<int[]> queue = new PriorityQueue<>((a, b) -> Integer.compare(a[1], b[1]));
        queue.add(new int[]{k,0});//1,0
        while(!queue.isEmpty()) {
            int[] node = queue.remove();
            int from = node[0];//1
            int delay = node[1];//0
            if(!visited.add(from)) continue;
            networkDelay = Math.max(networkDelay, delay);//0
            // if(visited.size() == n) return networkDelay;
            List<int[]> edges = adjList.get(from);//2,4
            if(edges != null) {
                for(int[] edge: edges) {//[2,4] -> 2
                    queue.add(new int[]{edge[0], delay + edge[1]});//
                }
            }
        }
        return visited.size() == n ? networkDelay : -1;
    }
}
