package Collection;
import java.util.LinkedList;
import java.util.Queue;

public class LinkedListQueueExample {
    public static void main(String[] args) {
        Queue<Integer>queue = new LinkedList<>();
        queue.offer(23);
         queue.offer(20);
          queue.offer(10);
           queue.offer(78);
           System.out.println(queue);
           queue.poll();
           System.out.println(queue);
    }
    
}
