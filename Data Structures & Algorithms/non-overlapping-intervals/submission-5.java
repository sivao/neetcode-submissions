class Solution {
    public int eraseOverlapIntervals(int[][] intervals) {
        // what is the size of intervals?
        // what is the range of start and end of intervals?
        // what is the size each interval?
        // test cases:
        // 1) input:[[1,2], [3,4], [5,6]], output: 0
        // 2) input:[[1,100], [1,2], [3,4], [5,6]], output: 1
        // 3) input:[[1,2], [1,4], [5,6]], output: 1
        // 4) input:[[1,2], [2,4], [5,6]], output: 2
        // 4) input: null, output: 0
        // 4) input: [[1,2]], output: 0
        return greedy(intervals);
        // return dynamic(intervals);
    }

    // TC: O(N^2), SC:O(N)
    private int dynamic(int[][] intervals) {
        if(intervals == null || intervals.length <= 1) return 0;
        Arrays.sort(intervals, (a, b) -> Integer.compare(a[0], b[0]));
        int[] dp = new int[intervals.length];
        for(int i=0; i<intervals.length; ++i) {
            dp[i] = 1;
            for(int j=0; j<i; ++j) {
                if(intervals[i][0] >= intervals[j][1]) {
                    dp[i] = Math.max(dp[i], dp[j]+1);
                }
            }
        }
        int maxNonOverlapping = Arrays.stream(dp).max().getAsInt();
        return intervals.length - maxNonOverlapping;
    }

    private int greedy(int[][] intervals) {
        // TC:O(NlogN), SC: O(N)
        if(intervals == null || intervals.length <= 1) return 0;
        Arrays.sort(intervals, (a,b) -> {
            return Integer.compare(a[0], b[0]);
        });
        int removalsCount = 0;
        // [[1,4],[1,2],[2,4]]
        // 
        int prevEnd = intervals[0][1];
        for(int i=1; i<intervals.length; ++i) {
            int[] cur = intervals[i];
            if(cur[0] >= prevEnd) {
                prevEnd = cur[1];
            } else {
                prevEnd = Math.min(prevEnd, cur[1]);
                ++removalsCount;
            }
        }
        return removalsCount;
    }
}
