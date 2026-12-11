class Solution {
    public int[][] insert(int[][] intervals, int[] newInterval) {
        // [1,3], [4,6], ni = [2,10]
        // [1,10], [4,6]
        // 
        // 
        // [1,3], [4,6], ni = [2,10]
        // temp=[1,3], ni=[2,5]
        // if(temp[0] <= ni[0] && ni[0] <= temp[1]) {
        // temp[1] = max(temp[1], ni[1]);
        // ni = null;
        // } else {
        // list.add(temp)
        // }
        // temp = 
        if(intervals == null) return new int[0][0];
        List<int[]> list = new ArrayList<>();
        int i = 0;
        while(i<intervals.length) {
            int[] interval = intervals[i];
            if(newInterval == null) { // no new interval
                list.add(interval);
                ++i;
            } else if(interval[1] < newInterval[0]) {//interval right end is ahead of new interval
                // add interval
                list.add(interval);
                ++i;
            } else if(newInterval[1] < interval[0]) { // new interval right is ahead
                // new interval = null;
                list.add(newInterval);
                newInterval = null;
            } else { // both are overlapping
                newInterval[0] = Math.min(interval[0], newInterval[0]);
                newInterval[1] = Math.max(interval[1], newInterval[1]);
                ++i;
            }
        }
        if(newInterval != null) 
            list.add(newInterval);
        int[][] res = new int[list.size()][2];
        for(int j =0;j<list.size();++j) {
            res[j] = list.get(j);
        }
        return res;
    }
}
