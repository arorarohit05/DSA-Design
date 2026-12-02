package S7;

import java.util.ArrayDeque;
import java.util.Deque;

//    F 5  10 20 R

public class DequeKnowledge {

    static void main() {
        Deque<Integer> deque = new ArrayDeque<>();

        deque.offerLast(10);
        deque.offerLast(20);

        deque.offerFirst(5);

        System.out.println(deque);

        System.out.println(deque.pollFirst());
        System.out.println(deque.pollLast());
    }

}
