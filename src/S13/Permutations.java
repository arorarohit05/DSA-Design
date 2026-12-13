package S13;

import java.util.ArrayList;
import java.util.List;

public class Permutations {

    // 1 2 3
    // f f f

    public static List<List<Integer>> permute(int nums[]){
        List<List<Integer>> result = new ArrayList<>();
        boolean[] used = new boolean[nums.length];

        backtrack(nums, used, result, new ArrayList<>());
        return result;
    }

    private static void backtrack(int[] nums, boolean[] used, List<List<Integer>> result, List<Integer> path){
        if(path.size() == nums.length){
            result.add(new ArrayList<>(path));
            return;
        }

        for(int i=0;i<nums.length;i++){
            if(used[i]){
                continue;
            }

            path.add(nums[i]);
            used[i] = true;

            backtrack(nums,used,result,path);

            path.remove(path.size()-1);
            used[i] = false;
        }
    }
    //path - [13]
    //used    TTT
    //nums.   123

    //result ->  123,132,

    //                []
//            2


    // nums -> 1 2 3
    //         T T F

    //list-> [12]

    static void main() {
        int nums[] = {1, 2, 3,4,5};
        List<List<Integer>> permutations = permute(nums);

        for (List list : permutations) {
            System.out.println(list);
        }
    }
}



//    for--- loop
//.   take option
//.    explire
//     undo

// // choice
  // take
//. backltrack
//. undo

// for each choiec
//     makechoice
//     backltrack
//     undochoice