class Solution {
    public int[][] kClosest(int[][] points, int k) {
        // is squaring of x and y coordinates and summing them causing overflow for 32 bit signed int?
        if(points == null || points.length == 0) return new int[0][0];
        if(points.length <= k) return points;
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> distance(b) - distance(a));
        for(int[] point: points) {
            pq.add(point);
            if(pq.size() > k) pq.remove();
        }
        int[][] res = new int[k][2];
        int idx = 0;
        while(!pq.isEmpty()) {
            res[idx++] = pq.remove();
        }
        return res;
    }

    private int distance(int[] x) {
        return x[0]* x[0] + x[1] * x[1];
    }
}
