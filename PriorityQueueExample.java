package Collection;

import java.util.Comparator;
import java.util.PriorityQueue;
import java.util.Queue;

// priorityQueue ==> Min Heap

public class PriorityQueueExample {
    public static void main(String[] args) {
        Queue<Integer>que = new PriorityQueue<>(Comparator.reverseOrder());
        que.offer(34);
        que.offer(12);
        que.offer(13);
        que.offer(60);
        que.offer(50);
        System.out.println(que);

        que.poll();
        System.out.println(que);
        System.out.println(que.peek());

    }
    
}
