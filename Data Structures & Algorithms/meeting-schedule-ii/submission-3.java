/**
 * Definition of Interval:
 * public class Interval {
 *     public int start, end;
 *     public Interval(int start, int end) {
 *         this.start = start;
 *         this.end = end;
 *     }
 * }
 */

class Solution {
    public int minMeetingRooms(List<Interval> intervals) {
        // [[0,40], [5,10], [15,20]]
        // what is the input? is it like array of arrays?
        // what is the size of array?
        // what is the range of start and end of interval?
        // sort, use priority queue for finding out rooms O(Nlogn), SC:O(N)
        if(intervals == null || intervals.size() == 0) return 0;
        int res = 0;
        // [(0,40),(5,10),(15,20)]
        // [(5,10),(15,20),(0,40)]
        Collections.sort(intervals, (a, b)-> a.start - b.start);
        PriorityQueue<Interval> pq = new PriorityQueue<>((a, b) -> Integer.compare(a.end, b.end));
        for(int i=0; i<intervals.size(); ++i) {
            while(!pq.isEmpty() && intervals.get(i).start >= pq.peek().end) {
                pq.remove();
            }
            pq.add(intervals.get(i));
            res = Math.max(res, pq.size());
        }
        return res;
    }
}
