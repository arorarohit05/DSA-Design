package Hashing;

import java.util.HashSet;
import java.util.Set;

public class ConsecutiveMaxLength {


    //arr= 100,4,200,1,3,2,1

    // set => 100,4,200,1,3,2
    public static int maxConsecutiveLength(int arr[]){
        Set<Integer> set = new HashSet<>();
        for(int num:arr){
            set.add(num);
        }

        int maxLength = 0;

        for(int num:set){// every sequence starting from each element
            if(set.contains(num-1)){// O(n)// TRICK
                continue;
            }

            // 4 3 2
            int length = 1;
            int currentNum = num;//100
            while(set.contains(currentNum+1)){// 100 200 1 -> predecessor
                length++;
                currentNum++;
            }
            maxLength = Math.max(maxLength,length);
        }

        // 1 2 3 7 8 9 15
        // 1 2 3

        // 2 3
        // 3
        // 7 8 9

                // 8 9
        // 9
        // 15

        // O(n)

        return maxLength;//4

    }

    static void main() {
        int arr[] = {100,4,200,1,3,2,1};// 1 2 3 4
        System.out.println(maxConsecutiveLength(arr));
    }
}
