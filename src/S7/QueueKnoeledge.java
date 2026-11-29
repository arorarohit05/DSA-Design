package S7;

import java.util.LinkedList;
import java.util.Queue;

public class QueueKnoeledge {


    static void main() {
        Queue<Integer> queue = new LinkedList<>();

        queue.add(10);
        queue.add(20);
        queue.add(30);

        System.out.println(queue.remove());

        System.out.println(queue.peek());

        System.out.println(queue.isEmpty());

    }
}

// HW - queue - circualr queue
