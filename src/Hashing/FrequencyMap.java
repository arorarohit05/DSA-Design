package Hashing;

import java.util.HashMap;
import java.util.Map;

public class FrequencyMap {

    // number, -> how many times
    public static void frequencyMap(int arr[]){
        Map<Integer,Integer> hm = new HashMap<>();

        for(int num:arr){
            if(hm.containsKey(num)){ // O(1)
                hm.put(num,hm.get(num)+1);
            }
            else{
                hm.put(num,1);
            }
        }

        System.out.println(hm);
    }
    // empty
    //2->2
    //3->3
    //1->1

    // 2 3 1 3 3 2

    static void main() {
        int arr[] = {2,3,1,3,3,2};
        frequencyMap(arr);
    }
}
