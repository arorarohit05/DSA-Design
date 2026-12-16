package S13;

import java.util.ArrayList;
import java.util.List;

// aaabcccdbdd

//

public class PartitionPalindrome {

    public static List<List<String>> partition(String s){
        List<List<String>> result = new ArrayList<>();
        backtrack(0,s,result,new ArrayList<>()); //state what u carrying
        return result;
    }

    // aabcb -
    //     a| a | bcb |
    //     0. 1.  234.5
    // start

    // path ->"a" "a" "b"

    //path ->  "aa" "b"
    private static void backtrack(int start,String s,List<List<String>> result,List<String > path){
        if(start == s.length()){
            result.add(new ArrayList<>(path));
            return;
        }

        for(int end=start;end<s.length();end++){
            String part = s.substring(start,end+1);

            if(!palindrome(part)){
                continue; // pruning - not continuing to the path which doesnt..
            }

            // choosen a path
            path.add(part);
            // backtrack
            backtrack(end+1,s,result,path);
            //undo
            path.remove(path.size()-1);
        }
    }


     // acbca
    //  l.  r
    public static boolean palindrome(String str){
        int left = 0;
        int right = str.length()-1;

        while(left<right){
            if(str.charAt(left) != str.charAt(right)){
                return false;
            }
            left++;
            right--;
        }
        return true;
    }

    // aA

    // path = [] -- called recursivel

    static void main() {
        String str = "aAb";
        List<List<String>> result= partition(str);

        for(List<String> ans:result){
            System.out.println(ans);
        }
    }
}

// aAb


// "a" "a" "b"
//list of list of striong

// subsets -> choose -> explore -> choose

// choose -> check for pruning-> explore -> undo
// chooze substring-> prusing -> explore -> undo
