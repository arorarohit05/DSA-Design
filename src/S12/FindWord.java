package S12;

public class FindWord {

    public static boolean exist(char[][] grid, String word){
        int rows = grid.length;
        int cols = grid[0].length;

        boolean[][] visited = new boolean[rows][cols];

        // starting from each cell in the gri
        for(int i=0;i<rows;i++){
            for(int j=0;j<cols;j++){
                if(search(grid,word,i,j,0,visited)){
                    return true;
                }
            }
        }

        return false;
    }

    private static boolean search(char[][] grid, String word, int row, int col, int index, boolean[][]visited){

        //pruning
        if(row<0 || row>=grid.length ||
          col<0 || col>=grid[0].length){
            return false;
        }

        // pruning
        if(grid[row][col] != word.charAt(index)){
            return false;
        }

        // prusing
        if(visited[row][col]){
            return false;
        }

        // base case: entire word got matche
        if(index == word.length()-1){
            return true;
        }


        visited[row][col]=true;
        // right
        boolean found = search(grid,word,row,col+1,index+1,visited) ||
                        search(grid,word,row,col-1,index+1,visited) ||
                        search(grid,word,row+1,col,index+1,visited) ||
                        search(grid,word,row-1,col,index+1,visited) ;

        visited[row][col] = false;
        return found;
    }

    static void main() {
        char[][] grid = {
                {'A','A','A','C'},
                {'A','B','C','E'},
                {'S','F','C','S'},
                {'A','D','E','E'},
        };

        // AAACX

        String word = "ABCCEDFB";

        System.out.println(exist(grid,word));
    }
}
