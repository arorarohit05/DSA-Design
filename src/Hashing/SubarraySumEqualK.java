package Hashing;

import java.util.HashMap;
import java.util.Map;

public class SubarraySumEqualK {

    public static int NoOfSubArraysSumK(int arr[], int k){
        Map<Integer,Integer> hm = new HashMap<>();
        // prefux sum, count

        int currSum = 0;
        int totalSubarrays = 0;
        hm.put(currSum,1);
        // 0->1

        for(int num:arr){
            // current prefix sum
            currSum = currSum + num;

            // increse subarrays if found
            if(hm.containsKey(currSum-k)){
                totalSubarrays = totalSubarrays + hm.get(currSum-k);
            }

            // maintain the hasmap for eacgh prefix sum
            if(hm.containsKey(currSum)){
                hm.put(currSum,hm.get(currSum)+1);
            }
            else{
                hm.put(currSum,1);
            }
        }

        return totalSubarrays;
    }

    static void main() {
        int arr[] = {10, 2, -2, -20, 10};
        int k = -10; // -10. [-20, 10][10, 2, -2, -20][ 2, -2, -20, 10]
        System.out.println(NoOfSubArraysSumK(arr,k));//3
    }
}
