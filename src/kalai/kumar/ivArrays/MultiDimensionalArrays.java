package kalai.kumar.ivArrays;

import java.util.Arrays;
import java.util.Scanner;

public class MultiDimensionalArrays {
    public static void main(String[] args) {

        /*
               1 2 3
               4 5 6
               7 8 9
         */

        Scanner in = new Scanner(System.in);
//        int[][] arr = new int[3][]; // mention row is mandatory, column not necessary
//        int[][] arr1 = {
//                {1,2,3}, // 0th index of the array i.e. arr1[row] i.e. arr1[0][1]
//                {4,5}, // 1st inder
//                {6,7,8,9}, // 2nd index // arr1[2] -> {6,7,8,9} // arr1[2][0] -> {6}
//        };

        // input  \\

        int[][] arr2 = new int[3][3];
        System.out.println(arr2.length); // no. of rows
        for (int row = 0; row < arr2.length; row++) {
            for (int col = 0; col < arr2[row].length; col++) {
                arr2[row][col] = in.nextInt();
            }
        }

        // output \\

        for (int row = 0; row < arr2.length; row++) {
            for (int col = 0; col < arr2[row].length; col++) {
                System.out.print(arr2[row][col] + " ");
            }
            System.out.println();
        }

        // more easier for loop for output \\

        for (int row = 0; row < arr2.length; row++) {
            System.out.println(Arrays.toString(arr2[row]));
        }

        // enhanced for loop for the output \\

        for(int[] ans : arr2){
            System.out.println(Arrays.toString(ans));
        }
//        for(int[] ans : arr2){
//            System.out.println(ans);  // this simple println(ans) is not working
//        }   //when 2D arrays input is taken from the user, but it works when the input is given manually
    }
}
