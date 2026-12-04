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
        // min heap for end times
        intervals.sort((a, b) -> Integer.compare(a.start, b.start));
        PriorityQueue<Integer> minHeap = new PriorityQueue<>();
        for (Interval interval : intervals) {
            // when the earliset ending previous meeting ends before current meeting, one room is free
            if (!minHeap.isEmpty() && interval.start >= minHeap.peek()) { 
                minHeap.poll(); // free one room
            }
            minHeap.offer(interval.end); // use one room for current meeting
        }
        return minHeap.size(); // the idle room stays in heap, so heap size at the end is the rooms we need
    }
}
