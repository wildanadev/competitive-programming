import java.util.ArrayDeque;
import java.util.Deque;

/**
 * NumberOfRecentCells
 */
public class NumberOfRecentCells {
    class RecentCounter {
        Deque<Integer> queue;

        public RecentCounter() {
            queue = new ArrayDeque<Integer>();
        }
        
        public int ping(int t) {
            queue.offer(t);
            while(queue.peek() < t - 3000) queue.poll();
            return queue.size();
        }
    }
}