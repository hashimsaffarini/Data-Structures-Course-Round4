package recursion;

import java.util.Queue;

public class QueueRecursion {

    static void printQueue(Queue<Integer> q, int size) {
        if (size == 0) return;
        int x = q.poll();
        System.out.println(x);
        q.offer(x);
        printQueue(q, size - 1);
    }

    static void reverseQueue(Queue<Integer> q) {
        if (q.isEmpty()) return;
        int x = q.poll();
        reverseQueue(q);
        q.offer(x);
    }
}
