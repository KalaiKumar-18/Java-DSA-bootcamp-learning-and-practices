package kalai.kumar.vv5Bactracking;

public class Q3Sudokuproblem {
    public static void main(String[] args) {
        int[][] board = {
                {5,3,0,0,7,0,0,0,0},
                {6,0,0,1,9,5,0,0,0},
                {0,9,8,0,0,0,0,6,0},
                {8,0,0,0,6,0,0,0,3},
                {4,0,0,8,0,3,0,0,1},
                {7,0,0,0,2,0,0,0,6},
                {0,6,0,0,0,0,2,8,0},
                {0,0,0,4,1,9,0,0,5},
                {0,0,0,0,8,0,0,7,9}
        };
        // System.out.println(solve(board)); // if display(board) in the return true above place - gives large ans
        if(solve(board)){
            display(board);
        }else{
            System.out.println(" Cannot Solve ");
        }
    }


    static boolean solve(int[][] board){
        int n = board.length;
        int row = -1;
        int col = -1;

        // this is how we are replacing r,c from arguments
        boolean emptyleft = true; // no empty items initially
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if(board[i][j] == 0){ // found an empty item
                    row = i;
                    col = j;
                    emptyleft = false; // empty item found in the row
                    break; // means one of the possible answers found
                }
            }
            // if you found empty item in the row, then break
            if(emptyleft == false){
                break;
            }
        }
        if(emptyleft == true){ // if no empty items found in the board
            return true; // means sudoku is solved
        }

        // backtrack
        for (int number = 1; number <= 9; number++) {
            if(isvalid(board, row, col, number)){
                board[row][col] = number; // changes made in the call
                if(solve(board)){
                    //display(board);
                    return true; // found the answer
                }else{
                    board[row][col] = 0; // backtrack
                }
            }
        }
        return false;
    }

    static void display(int[][] board){
        for(int[] row : board){
            for(int num : row){
                System.out.print(num + " ");
            }
            System.out.println();
        }
    }

    static boolean isvalid(int[][] board, int row, int col, int number){
        // check the row
        for (int i = 0; i < board.length; i++) {
            // check if the number is in the row
            if(board[row][i] == number){
                return false;
            }
        }

        for (int i = 0; i < board.length; i++) {
            // check if the number is in the row
            if(board[i][col] == number){
                return false;
            }
        }

//        // check the col
//        for(int[] nums : board){
//            // check if the number is in the col
//            if(nums[col] == number){
//                return false;
//            }
//        }

        int sqrt = (int)(Math.sqrt(board.length));
        int rowstart = row - row % sqrt;
        int colstart = col - col % sqrt;

        // checking within its 3*3 matrix within the sudoku board
        for (int r = rowstart; r < rowstart + sqrt; r++) {
            for (int c = colstart; c < colstart + sqrt; c++) {
                if(board[r][c] == number){
                    return false;
                }
            }
        }
        return true;
    }
}
