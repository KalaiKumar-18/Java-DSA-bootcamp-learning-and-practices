package kalai.kumar.vv5Bactracking;

/*
    Q1. Given N, place N number of queens in an n*n board and display the boards and the no.of possibilities
    done by using recursion and Bactracking along with soe logics for checking the queens right place
 */
public class Q1NQueens {
    public static void main(String[] args) {
        int n = 5;
        boolean[][] board = new boolean[n][n];
        System.out.println(queen(board, 0));
    }
    static int queen(boolean[][] board, int row){
        if(row == board.length){
            display(board);
            System.out.println();  // new line between the displays in output
            return 1;
        }
        int count = 0;
        //placing the queen and checking for the row and col
        for (int col = 0; col < board.length; col++) {
            // place the queen if it is safe
            if(isSafe(board, row, col)){
                board[row][col] = true;
                count += queen(board,row+1); // recursion
                board[row][col] = false; // backtracking
            }
        }
        return count;
    }

    static void display(boolean[][] board){
        for(boolean[] row : board){
            for(boolean element : row){
                if(element){
                    System.out.print("Q ");
                }else{
                    System.out.print("X ");
                }
            }
            System.out.println();
        }
    }

    static boolean isSafe(boolean[][] board, int row, int col){
        // check vertical row
        for (int i = 0; i < row; i++) {
            if(board[i][col]) return false;  // col remains same only row will change to check straight up cells
        }
        // check left diagonal
        int maxLeft = Math.min(row,col);   // explained in notes why min of row and col
        for (int i = 1; i <= maxLeft; i++) {
            if(board[row-i][col-i]) return false;
        }
        // check right diagonal
        int maxRight = Math.min(row, board.length-col-1);
        for (int i = 1; i <= maxRight; i++) {
            if(board[row-i][col+i]) return false;
        }
        return true;
    }
}
