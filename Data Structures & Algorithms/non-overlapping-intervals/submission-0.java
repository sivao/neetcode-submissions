class Solution {
    public int eraseOverlapIntervals(int[][] intervals) {
        if(intervals == null || intervals.length <= 1) return 0;
        Arrays.sort(intervals, (a,b) -> {
            if(a[0] == b[0]) return Integer.compare(a[1], b[1]);
            else return Integer.compare(a[0], b[0]);
        });
        int removalsCount = 0;
        // [[1,2],[1,4],[2,4]]
        // 
        int[] last = intervals[0];
        for(int i=1; i<intervals.length; ++i) {
            int[] cur = intervals[i];
            if(cur[0] >= last[1]) {
                last = cur;
            } else {
                last[1] = Math.min(last[1], cur[1]);
                ++removalsCount;
            }
        }
        return removalsCount;
    }
}
