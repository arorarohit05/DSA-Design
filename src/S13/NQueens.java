package S13;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class NQueens {

    public static List<List<String>> solveQueens(int n){
        List<List<String>> result = new ArrayList<>();

        char[][] board = new char[n][n];
        for(char[] row:board){
            Arrays.fill(row,'.');
        }

        backtrack(0,board,result,n);

        return result;
    }

    public static void backtrack(int row, char[][] board,List<List<String>> result, int n){

        // base case
        if(row == n){
            List<String> solution = new ArrayList<>();
            for(char[] brow : board){
                solution.add(new String(brow));
            }
            result.add(solution);
            return;
        }

        for(int col = 0;col<n;col++){
            if(isSafe(row,col,board,n)){
                board[row][col] = 'q';
                backtrack(row+1,board,result,n);
                board[row][col] = '.';
            }
        }
    }

    // column and diagbols -2
    public static boolean isSafe(int row, int col, char[][] board, int n){
       //fist
        for(int i=row-1;i>=0;i--){
            if(board[i][col] == 'q'){
                return false;
            }
        }

        // seconf
        int i = row-1;
        int j= col-1;

        while(i>=0 && j>=0){
            if(board[i][j]=='q'){
                return false;
            }
            i--;
            j--;
        }

        // third
        i=row-1;
        j = col+1;

        while(i>=0 && j<n){
            if(board[i][j]=='q'){
                return false;
            }
            i--;
            j++;
        }

        return true;
    }

  //
//.
    //
    // row =

    // [ . . . . ]
    // [ . . . . ]
    // [ . . . . ]
    // [ . . . . ]


    static void main() {
        int n = 5;
        List<List<String>> result = solveQueens(n);

        for(List<String> ans:result){
            for(String s : ans) {
                System.out.println(s);
            }
            System.out.println();
        }
    }
}

// . . Q .
// Q . . .
//
//