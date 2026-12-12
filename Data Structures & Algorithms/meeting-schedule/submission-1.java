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
    public boolean canAttendMeetings(List<Interval> intervals) {
        if(intervals == null) return false;
        if(intervals.size() <= 1) return true;
        Collections.sort(intervals, (a, b) -> Integer.compare(a.start, b.start));
        for(int i=1; i<intervals.size(); ++i) {
            if(intervals.get(i).start < intervals.get(i-1).end) return false;
        }
        return true;
    }

    private boolean stack(List<Interval> intervals) {
        // TC: O(NlogN), SC: O(N)
        if(intervals == null) return false;
        if(intervals.size() <= 1) return true;
        Collections.sort(intervals, (a, b) -> Integer.compare(a.start, b.start));
        Stack<Interval> stack = new Stack<>();
        for(Interval interval: intervals) {
            if(stack.isEmpty() || stack.peek().end <= interval.start)
                stack.push(interval);
        }
        return stack.size() == intervals.size();
    }
}
