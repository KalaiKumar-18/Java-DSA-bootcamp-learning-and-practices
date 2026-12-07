package kalai.kumar.vv3BitWiseNumberSystems;

import java.util.Arrays;

/*
   Q10. Flip the image - first flip each column and then invert them to get the answer
   done using the swap used in the 2d arrays and binary search etc...
   first reverse each column and then invert them using the XOR coz 0 XOR 1 gives 1 and 1 XOR 1 gives 0
   hence we will get the answer by using swap and xor at a time.

   Asked in google interview
 */
public class Q10FlipAndInvertImage {
    public static void main(String[] args) {
        int[][] arr = {
                {1,1,0},
                {1,0,1},
                {0,0,0}
        };
        fun(arr);
    }
    static void fun(int[][] arr){
        for(int[] row : arr){
            for (int col = 0; col < (arr[0].length + 1) / 2; col++) {
                int temp = row[col] ^ 1;
                row[col] = row[arr[0].length-col-1] ^ 1;
                row[arr[0].length-col-1] = temp;
            }
            //System.out.println(Arrays.toString(row));
        }
        System.out.println(Arrays.deepToString(arr));
    }
}
