class Solution {
    public int[][] merge(int[][] intervals) {
        // what is the size of intervals?
        // what is the range of the range of interval?
        // is input modifiable?
        // test cases:
        // 1) input: [[1,5], [2,3], [3,4], [4,5], [5,9]], output: [[1,9]]
        // 2) input: [[1,5],[3,6],[6,9],[10,15]], output: [[1,9],[10,15]]
        // 3) input: [[3,4],[1,5]], output: [[1,5]]
        // 4) input: [[10,15],[1,5]], output: [[1,5],[10,15]]
        // 5) input: [[1,5]], output: [[1,5]]
        // 6) input: null, output: [[]]
        // 7) input: [[]], output: [[]]
        // 1) sort the intervals based on 0th index and then merge. TC:O(NlogN), SC:O(N)
        if(intervals == null || intervals.length == 0) return new int[0][0];
        if(intervals.length == 1) return intervals;
        Arrays.sort(intervals, (a, b) -> a[0]-b[0]);
        List<int[]> list = new ArrayList<>(intervals.length);
        list.add(intervals[0]);
        for(int i=1; i < intervals.length; ++i) {
            int[] top = list.get(list.size()-1);
            int[] cur = intervals[i];
            if(cur[0] > top[1]) {
                list.add(cur);
            } else {
                top[0] = Math.min(top[0], cur[0]);
                top[1] = Math.max(top[1], cur[1]);
            }
        }
        int[][] res = new int[list.size()][2];
        for(int j=0; j<list.size(); ++j) {
            res[j] = list.get(j);
        }
        return res;
    }
}
