package kalai.kumar.vv5Bactracking;

// ***** Explanation are in the NOTES *****

import java.util.ArrayList;

public class F1Maze {
    public static void main(String[] args) {
        //System.out.println(count(3,3));
        //path("",3,3);
        System.out.println(pathRet("", 3,3));
        System.out.println(pathdia("",3,3));

        boolean[][] maze = {
                {true, true, true},
                {true, false, true},
                {true, true, true}
        };
        pathrest("", maze, 0,0);
    }
    // Q1 in 3*3 matrix reach the destination from 0,0 to 3,3 by only moving right or down?
    // return the count of ways to reach the destination
    static int count(int r, int c){
        if( r == 1 || c == 1){
            return 1; // breaking condition for the recursions
        }
        int right = count(r-1, c); // in notes as per flow of the recursion tree
        int left = count(r, c-1);
        return left + right;
    }

    //Q2 printing the paths for the above question
    static void path(String p, int r, int c){
        if(r == 1 && c == 1){
            System.out.println(p);
            return;
        }
        if(r > 1){
            path(p + 'D', r - 1, c);
        }
        if(c > 1){
            path(p + 'R', r, c - 1);
        }
    }


    // same in array list output printing
    static ArrayList<String> pathRet(String p, int r, int c){
        if(r == 1 && c == 1){
            ArrayList<String> list = new ArrayList<>();
            list.add(p);
            return list;
        }
        ArrayList<String> ans = new ArrayList<>();
        if(r > 1){
            ans.addAll(pathRet(p + 'D', r - 1, c));
        }
        if(c > 1){
            ans.addAll(pathRet(p + 'R', r, c - 1));
        }
        return ans;
    }


    // Same above problem but you can also go DIAGONALLY also, print the paths
    static ArrayList<String> pathdia(String p, int r, int c){
        if(r == 1 && c == 1){
            ArrayList<String> list = new ArrayList<>();
            list.add(p);
            return list;
        }
        ArrayList<String> ans = new ArrayList<>();
        if(r > 1 && c > 1){
            ans.addAll(pathdia(p + 'D', r-1, c-1));
        }
        if(r > 1) ans.addAll(pathdia(p + 'V', r-1, c));
        if(c > 1) ans.addAll(pathdia(p + 'H', r, c-1));
        return ans;
    }


    // Maze with restriction like 3*3 matrix has obstacle river in (2,2), print the paths
    static void pathrest(String p, boolean[][] maze, int r, int c){
        if(r == maze.length - 1 && c == maze[0].length-1){
            System.out.println(p);
            return;
        }
        if(maze[r][c] == false) return;
        if(r < maze.length - 1) pathrest(p + 'D', maze, r+1, c);
        if(c < maze[0].length - 1) pathrest(p + 'R', maze, r, c+1);
    }
}
