package S12;

import java.util.ArrayList; // - dynamic
import java.util.LinkedList;
import java.util.List;

public class SubsetsOfArray {

    public static ArrayList<ArrayList<Integer>> subsets(int nums[]){
        ArrayList<ArrayList<Integer>> result = new ArrayList<>();
        backTrack(0,nums,result,new ArrayList<>()); //state
        return result;
    }

    // 1,2,3
    // 0
    public static void backTrack(int i, int nums[],ArrayList<ArrayList<Integer>> result,ArrayList<Integer> currentPath){
        if(i == nums.length){
            result.add(new ArrayList<>(currentPath)); // 12
            return;
        }


        // choice 1
        currentPath.add(nums[i]);
        backTrack(i+1,nums,result,currentPath);

        // choice 2
        currentPath.remove(currentPath.size()-1);
        backTrack(i+1,nums,result,currentPath);
    }
    // 123
    //12
    // 13
    // 1
    // 23
    //2
    //3
    //[]

    // list -> list1
    //         l2
    //           l3

    // bt(1,2,3) -> c1. -> 1 + bt(23) -> c1. 12 + bt(3)   -> c1. 123 -> returned
    //                                                       c2.  12. ->



    //                                   c2. 1 + bt(3).  13
    //                                                    1


    //              c2. -> bt(23)  -> 2        23, 2
    //                                []       3,[]

    static void main() {

        int nums[] = {1,2,3};
        ArrayList<ArrayList<Integer>> subsets = subsets(nums);

        for(ArrayList list:subsets){
            System.out.println(list);
        }
    }
}
