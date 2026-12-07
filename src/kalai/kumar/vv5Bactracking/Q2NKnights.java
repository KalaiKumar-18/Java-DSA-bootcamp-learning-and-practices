package kalai.kumar.vv5Bactracking;

// same as knight problem but here we are doing with more arguments in the recursion call to eliminate the for loop
// using same recursion and backtracking and some logics for the knights place check whether it's safe or not

public class Q2NKnights {
    public static void main(String[] args) {
        int n = 4;
        boolean[][] board = new boolean[n][n];
        place(board, 0, 0, 4);


        //System.out.println(knight(board,0));  // not sure about this
    }
    static void place(boolean[][] board, int row, int col, int knights){
        if(knights == 0){
            display(board);
            System.out.println();
            return;
        }
        if(row == board.length-1 && col == board.length){
            return;
        }
        if(col == board.length){
            place(board, row+1, 0, knights);
            return;
        }
        if(isSafe(board, row, col)){
            board[row][col] = true;
            place(board, row, col+1, knights-1);
            board[row][col] = false;
        }
        place(board, row, col+1, knights);
    }

    static boolean isSafe(boolean[][] board, int row, int col){
        if(isvalid(board,row-2,col+1)){
            if(board[row-2][col+1]){
                return false;
            }
        }
        if(isvalid(board,row-2,col-1)){
            if(board[row-2][col-1]){
                return false;
            }
        }
        if(isvalid(board,row-1,col-2)){
            if(board[row-1][col-2]){
                return false;
            }
        }
        if(isvalid(board,row-1,col+2)){
            if(board[row-1][col+2]){
                return false;
            }
        }
        return true;
    }

    // do not repeat it, hence this function is created
    static boolean isvalid(boolean[][] board, int row, int col){
        if(row >= 0 && row < board.length && col >= 0 && col < board.length){
            return true;
        }
        return false;
    }

    static void display(boolean[][] board){
        for(boolean[] row : board){
            for(boolean element : row){
                if(element){
                    System.out.print("K ");
                }else{
                    System.out.print("O ");
                }
            }
            System.out.println();
        }
    }



    static int knight(boolean[][] board, int row){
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
                count += knight(board,row+1); // recursion
                board[row][col] = false; // backtracking
            }
        }
        return count;
    }
}
