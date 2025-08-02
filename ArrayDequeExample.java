package Collection;

import java.util.ArrayDeque;

public class ArrayDequeExample {

    public static void main(String[] args) {
        ArrayDeque<Integer> ArrDe = new ArrayDeque<>();
        ArrDe.offer(78);
        ArrDe.offer(45);
        ArrDe.offer(23);
        ArrDe.offer(20);
        System.out.println(ArrDe);

        // add element from starting
        ArrDe.offerFirst(10);
        System.out.println(ArrDe);

        ArrDe.offerLast(90);
        System.out.println(ArrDe);

        ArrDe.poll();
        System.out.println(ArrDe); // starting se deletion hoga

        ArrDe.pollFirst();
        System.out.println(ArrDe);

        ArrDe.peek();
        System.out.println(ArrDe);

        ArrDe.peekFirst();
        System.out.println(ArrDe);

        ArrDe.peekLast();
        System.out.println(ArrDe);

    }

}
