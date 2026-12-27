package Heap;

import java.util.PriorityQueue;

public class TopK {

    //[3, 2, 1, 5, 6, 4]...n
    //  find top k largest elements-> top 2 -> 6 5
    // min heap = k element = 2 elements -> largest k elements

    //    5
    // 6

    //N* logk



    // sorting -> nlogn
    // [1 2 3 4 5 6]
    //  0 1 2 3 4 5
    // -> n=6
    // top 2

    public static void topK(int arr[], int k){
        PriorityQueue<Integer> pq = new PriorityQueue<>();// 2. // minheap

        for(int num:arr){
            pq.offer(num);

            if(pq.size()>k){
                pq.poll();// least out of those k+1 elements
            }
        }

        System.out.println(pq.peek());// kth lartgest element

        // printing all top k elements
        while(!pq.isEmpty()){
            System.out.println(pq.poll());
        }




    }
    // kth top eleement - top 5
    // heap of how much size = 5
    // min heap- at the top its min of top 5
    //  5
    //6

    static void main() {
        int arr[] = {3,2,1,5,6,4};
        int k = 2;
        topK(arr,k);
    }
}

// top k largest -> min heap of size k
// top k smallest -> max heap of size k
