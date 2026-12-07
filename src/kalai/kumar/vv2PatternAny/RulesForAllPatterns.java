package kalai.kumar.vv2PatternAny;

import java.util.ArrayList;
import java.util.List;

/*
 1. Number of lines = number of rows = number of times the loop will run
 2. Identify for every row number, (i)-> How many columns are there,(ii)->What type of elements are in the columns
 3. What do you need to print
 */
public class RulesForAllPatterns {
    public static void main(String[] args) {
        pattern20(5);
    }
    static void pattern1(int n){
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
    static void pattern2(int n){
        for (int i = 1; i <= n; i++) {
            // for every row, run the column
            for (int j = 1; j <= i; j++) {
                System.out.print("* ");
            }
            // when one row is printed, add a new line
            System.out.println();
        }
    }
    static void pattern3(int n){
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n-i; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
    static void pattern4(int n){
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print(j+" ");
            }
            System.out.println();
        }
    }
    static void pattern5(int n){
        for (int i = 0; i < n*2; i++) {
            if(i<n) {
                for (int j = 0; j < i; j++) {
                    System.out.print("*");
                }
                System.out.println();
            }else {
                for (int j = 0; j < (n*2)-i; j++) {
                    System.out.print("*");
                }
                System.out.println();
            }
        }
    }
    static void pattern6(int n){
        for (int rows = 1; rows <= n; rows++) {
            for (int spaces = n; spaces > rows; spaces--) {
                System.out.print(" ");
            }
            for (int col = 1; col <= rows; col++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
    static void pattern7(int n){
        for (int rows = 1; rows <= n; rows++) {
            for (int spaces = 1; spaces < rows; spaces++) {
                System.out.print(" ");
            }
            for (int col = rows; col <= n; col++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
    static void pattern8(int n){
        for (int rows = 0; rows < n; rows++) {
            for (int spacees = rows; spacees < n-1; spacees++) {
                System.out.print(" ");
            }
            for (int cols = 0; cols <= rows; cols++) {
                System.out.print("*");
            }
            for (int col2 = 1; col2 <= rows; col2++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
    static void pattern9(int n){
        for (int rows = 0; rows < n; rows++) {
            for (int spacees = 0; spacees < rows; spacees++) {
                System.out.print(" ");
            }
            for (int cols = rows; cols < n-2; cols++) {
                System.out.print("*");
            }
            for (int col2 = rows; col2 < n-3; col2++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
    static void pattern10(int n){
        for (int rows = 0; rows < n; rows++) {
            for (int spaces = rows; spaces < n - 1; spaces++) {
                System.out.print(" ");
            }
            for (int cols = 0; cols <= rows; cols++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }
    static void pattern11(int n){
        for (int rows = 0; rows < n; rows++) {
            for (int spces = 0; spces < rows; spces++) {
                System.out.print(" ");
            }
            for (int cols = rows; cols < n; cols++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }
    static void pattern12(int n){
        for (int rows = 0; rows < n; rows++) {
            for (int spces = 0; spces < rows; spces++) {
                System.out.print(" ");
            }
            for (int cols = rows; cols < n; cols++) {
                System.out.print("* ");
            }
            System.out.println();
        }
        for (int rows = 0; rows < n; rows++) {
            for (int spaces = rows; spaces < n - 1; spaces++) {
                System.out.print(" ");
            }
            for (int cols = 0; cols <= rows; cols++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }
    static void pattern14(int n){
        for (int row = n-1; row >= 0; row--) {
            for (int col = 0; col < 2*n-1; col++) {
                if(row==n-1){
                    System.out.print("*");
                }else if(col==n-1-row || col==n-1+row){
                    System.out.print("*");
                }else{
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }
    static void pattern15(int n){
        for (int rows = 0; rows < n; rows++) {
            for (int cols = 0; cols < 2*n; cols++) {
                if(cols==n-1-rows || cols==n-1+rows){
                    System.out.print("*");
                }else{
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
        for (int rows = n-1; rows > 0; rows--) {
            for (int cols = 0; cols < 2*n; cols++) {
                if(cols==n-rows || cols==n-2+rows){
                    System.out.print("*");
                }else{
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }
    static void pattern16(int n){
        List<List<Integer>> result = new ArrayList<>();
        if(n==0) System.out.println(result);;
        List<Integer> firstrow = new ArrayList<>();
        firstrow.add(1);
        result.add(firstrow);
        if(n==1) System.out.println(result);;
        for (int i = 1; i < n; i++) {
            List<Integer> prevrow = result.get(i-1);
            ArrayList<Integer> row = new ArrayList<>();
            row.add(1);
            for (int j = 0; j < i - 1; j++) {
                row.add(prevrow.get(j)+prevrow.get(j+1));
            }
            row.add(1);
            result.add(row);
        }

        for(List<Integer> row : result){
            for (int i = 0; i < n-result.indexOf(row); i++) {
                System.out.print("  ");
            }
            for(int num : row){
                System.out.print(num+"   ");
            }
            System.out.println();
        }
    }
    static void pattern18(int n){
        for (int rows = 0; rows <= 2*n; rows++) {
            if(rows<n) {
                for (int stars = rows; stars < n; stars++) {
                    System.out.print("*");
                }
                for (int cols = 1; cols <= rows; cols++) {
                    System.out.print("  ");
                }
                for (int stars1 = rows; stars1 < n; stars1++) {
                    System.out.print("*");
                }
                System.out.println();
            }
            if(rows>n){
                for (int stars = 0; stars < rows-n; stars++) {
                    System.out.print("*");
                }
                for (int cols = rows-n; cols < n; cols++) {
                    System.out.print("  ");
                }
                for (int stars1 = 0; stars1 < rows-n; stars1++) {
                    System.out.print("*");
                }
                System.out.println();
            }
        }
    }
    static void pattern19(int n){
        for (int rows = 0; rows < 2*n; rows++) {
            if(rows<n){
                for (int stars = 0; stars < rows; stars++) {
                    System.out.print("*");
                }
                for (int cols = rows; cols < n; cols++) {
                    System.out.print("  ");
                }
                for (int stars2 = 0; stars2 < rows; stars2++) {
                    System.out.print("*");
                }
                System.out.println();
            }
            if(rows>=n){
                for (int stars = rows-n; stars < n; stars++) {
                    System.out.print("*");
                }
                for (int cols = 0; cols < rows-n; cols++) {
                    System.out.print("  ");
                }
                for (int stars2 = rows-n; stars2 < n; stars2++) {
                    System.out.print("*");
                }
                System.out.println();
            }
        }
    }
    
    static void pattern20(int n){
        for (int rows = 0; rows < n; rows++) {
            if(rows==0 || rows==n-1){
                for (int cols = 0; cols < n - 1; cols++) {
                    System.out.print("*");
                }
            }else{
                for (int cols = 0; cols < n - 1; cols++) {
                    if(cols==0 || cols==n-2){
                        System.out.print("*");
                    }else{
                        System.out.print(" ");
                    }
                }
            }
            System.out.println();
        }
    }
//    static void pattern5(int n){
//        for (int i = 1; i <= 2*n; i++) {
//            int col = i > n ? 2*n - i : i;           // alternate one for pattern 5
//            for (int j = 1; j <= col; j++) {
//                System.out.print("*");
//            }
//            System.out.println();
//        }
//    }
     static void pattern28(int n) {
        for (int i = 1; i <= 2 * n; i++) {
            int col = i > n ? 2 * n - i : i;
            int noOfcol = n-col;
            for (int j = 0; j < noOfcol; j++) {
                System.out.print(" ");
            }
            for (int j = 1; j <= col; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }
    static void pattern30(int n){
        for (int row = 1; row <= n; row++) {
            for (int spaces = 1; spaces <= n-row; spaces++) {
                System.out.print("  ");
            }
            for (int col = row; col >= 1; col--) {
                System.out.print(col+" ");
            }
            for (int col2 = 2; col2 <= row; col2++) {
                System.out.print(col2+" ");
            }
            System.out.println(" ");
        }
    }

    static void pattern17(int n){
        for (int row = 1; row <= n*2-1; row++) {
            int c = row>n ? 2*n - row : row;
            for (int spaces = 1; spaces <= n-c; spaces++) {
                System.out.print("  ");
            }
            for (int col = c; col >= 1; col--) {
                System.out.print(col+" ");
            }
            for (int col2 = 2; col2 <= c; col2++) {
                System.out.print(col2+" ");
            }
            System.out.println(" ");
        }
    }
    static void pattern31(int n){
       // int og = n;
        int size = 2*n-1;
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                int ans = n - Math.min(Math.min(i,j),Math.min(size-1-i,size-1-j));
                System.out.print(ans+ " ");
            }
            System.out.println();
        }
    }

    // starting found base solution for pattern 31
    static void pattern311(int n){
        int size = 2*n;
        for (int i = 0; i <= size; i++) {
            for (int j = 0; j <= size; j++) {
                int ans = n - Math.min(Math.min(i,j),Math.min(size-i,size-j));
                System.out.print(ans+ " ");
            }
            System.out.println();
        }
    }

    static void pattern13(int n){
        for (int row = 0; row < n; row++) {
            for (int col = 0; col < 2*n-1; col++) {
                if(row==n-1){
                    System.out.print("*");
                }else if(col==n-1-row || col==n-1+row){
                    System.out.print("*");
                }else{
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }
}
