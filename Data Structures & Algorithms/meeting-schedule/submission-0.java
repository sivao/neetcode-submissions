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
        Collections.sort(intervals, (a, b) -> Integer.compare(a.start, b.start));
        Stack<Interval> stack = new Stack<>();
        for(Interval interval: intervals) {
            if(stack.isEmpty() || stack.peek().end <= interval.start)
                stack.push(interval);
        }
        return stack.size() == intervals.size();
    }
}
