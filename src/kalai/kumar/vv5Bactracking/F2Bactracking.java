package kalai.kumar.vv5Bactracking;

import java.util.ArrayList;
import java.util.Arrays;

public class F2Bactracking {
    public static void main(String[] args) {
        boolean[][] maze = {
                {true, true, true},
                {true, true, true},
                {true, true, true}
        };
//        allpath("", maze, 0, 0);
//        System.out.println(allpathret("", maze, 0, 0));

        int[][] path = new int[maze.length][maze[0].length];
        pathprint("", maze, 0, 0, path, 1);
    }
    static void allpath(String p, boolean[][] maze, int r, int c){
        if(r == maze.length - 1 && c == maze[0].length - 1){
            System.out.println(p);
            return;
        }
        if(maze[r][c] == false) return;
        // I am considering this block in my path
        maze[r][c] = false;
        if(r < maze.length - 1) allpath(p + 'D', maze, r+1, c);
        if(c < maze[0].length - 1) allpath(p + 'R', maze, r, c+1);
        if(r > 0) allpath(p + 'U', maze, r-1, c);
        if(c > 0) allpath(p + 'L', maze, r, c-1);
        maze[r][c] = true;
    }

    static ArrayList<String> allpathret(String p, boolean[][] maze, int r, int c){
        if(r == maze.length - 1 && c == maze[0].length - 1){
            ArrayList<String> list = new ArrayList<>();
            list.add(p);
            return list;
        }
        ArrayList<String> ans = new ArrayList<>();

        if(maze[r][c] == false) return ans;
        // I am considering this block in my path
        maze[r][c] = false;
        if(r < maze.length - 1) ans.addAll(allpathret(p + 'D', maze, r+1, c));
        if(c < maze[0].length - 1) ans.addAll(allpathret(p + 'R', maze, r, c+1));
        if(r > 0) ans.addAll(allpathret(p + 'U', maze, r-1, c));
        if(c > 0) ans.addAll(allpathret(p + 'L', maze, r, c-1));
        maze[r][c] = true;
        // this line is where the function will be over
        // so before the function gets removed, also remove the changes that were made by that function
        return ans;
    }



    // same problem printing the path in string along with the directions in numbers like in matrix
    // using backtracking method to restore the changes and printing the answers accordingly
    static void pathprint(String p, boolean[][] maze, int r, int c, int[][] path, int step){
        if(r == maze.length-1 && c == maze[0].length-1){
            path[r][c] = step; // adding the final step number in the matrix's final destination cell
            // coz this step won't go further so we are storing here
            for(int[] ans : path){
                System.out.println(Arrays.toString(ans));  // printing the step number paths
            }
            System.out.println(p); // printing the directions in strings
            return;
        }
        if(maze[r][c] == false){
            return;
        }
        maze[r][c] = false; // making the path false for the current recursion
        path[r][c] = step; // storing the step number in the path matrix
        if(r < maze.length-1){
            pathprint(p + 'D', maze, r+1, c, path, step+1);
        }
        if(c < maze[0].length-1){
            pathprint(p + 'R', maze, r, c+1, path, step+1);
        }
        if(r > 0){
            pathprint(p + 'U', maze, r-1, c, path, step+1);
        }
        if(c > 0){
            pathprint(p + 'L', maze, r, c-1, path, step+1);
        }

        // here we use backtracking to restore the changes made by the recursion
        maze[r][c] = true;
        path[r][c] = 0;
    }
}
