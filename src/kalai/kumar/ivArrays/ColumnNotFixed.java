package kalai.kumar.ivArrays;

import java.util.Arrays;

public class ColumnNotFixed {
    public static void main(String[] args) {
        int[][] arr = {         // int arr[][] is also correct but int[][] arr is good in java
                {1,2,3},
                {4,5},
                {6,7,8,9},
        };
//        for (int row = 0; row < arr.length; row++) {
//            for (int col = 0; col < arr[row].length; col++) {
//                System.out.print(arr[row][col]);
//            }
//            System.out.println();
//        }
        for(int[] print : arr){
            System.out.println(Arrays.toString(print));
        }
    }
}
