package Heap;

import java.util.Collections;
import java.util.PriorityQueue;

public class PQBasics {


    static void main() {
        PriorityQueue<Integer> pq = new PriorityQueue<>();// min heap..
        // u are always accessible to root.
        pq.offer(5);
        pq.offer(2);
        pq.offer(1);
        pq.offer(8);

        while(!pq.isEmpty()){
            System.out.println(pq.poll());
        }

        // 10000
        // create heap -> k size

        // min/max

        System.out.println(pq.peek());
        System.out.println(pq.poll());
        System.out.println(pq.peek());
        System.out.println(pq.poll());
        System.out.println(pq.peek());

        PriorityQueue<Integer> pq1 = new PriorityQueue<>(Collections.reverseOrder()); // max heap
        pq1.offer(5);
        pq1.offer(2);
        pq1.offer(1);
        pq1.offer(8);

        System.out.println(pq1.peek());
        System.out.println(pq1.poll());
        System.out.println(pq1.peek());

        System.out.println(pq1.size());
        System.out.println(pq1.isEmpty());
    }
}
