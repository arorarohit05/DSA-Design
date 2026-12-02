package S7;

import java.util.ArrayDeque;
import java.util.Deque;

public class SlidingWindowMax {
    // 0 1 2 3 4 5
    //{4,2,3,1,5,2} = 6
    // k = 3

    //
    //[0 1 2 ]
    public static int[] maxSlidingWindow(int[] nums, int k){
        int n = nums.length;
        int[] result = new int[n-k+1];

        Deque<Integer> deque = new ArrayDeque<>();
       // 1 ,2,3...
        for(int i=0;i<n;i++){
            // REMOVE EXPIRED ELEMENT FROM FRONT
            while(!deque.isEmpty() && deque.peekFirst()<=i-k){
                deque.removeFirst();
            }

            // SMALLER OR EQUAL FROM REAR
            while(!deque.isEmpty() && nums[deque.peekLast()]<=nums[i]){
                deque.removeLast();
            }
            // inserted at last
            deque.offerLast(i);//indexes

            if(i >= k-1){ // if window is covered - 1 /2 / 3
                int maxCurrentIndex = deque.peekFirst();
                result[i-k+1] = nums[maxCurrentIndex];
            }

           //  0 1 2 3 4 5
           //  0 1 2 3
        }


        return result;
    }

    static void main() {
        int k = 3;// 3
        int arr[] = {4,2,3,1,5,2};// 100
        // 4,3,5,5

        int ans[] = maxSlidingWindow(arr , k);
        for(int i:ans){
            System.out.println(i);
        }
    }
}
