package kalai.kumar.vv0Searching;

import java.util.Arrays;

public class SearchIn2DArray {
    public static void main(String[] args) {
        int[][] a = {
                {1,2,3},
                {12,23,4,14},
                {11,22,33},
                {3,13,4,14,5,15},
        };

        int target = 15;
        int ans = fun(a,target);
        System.out.println(ans);
        int[] ans1 = fun1(a,target);
        System.out.println(Arrays.toString(ans1));

        System.out.println(max(a));

        System.out.println(min(a));
    }

                    // finding the value of the array, if found return the value itself \\
    static int fun(int[][] a, int target){
        if(a.length == 0){
            return -1;
        }
        for (int i = 0; i < a.length; i++) {
            for (int j = 0; j < a[i].length; j++) {
                if(a[i][j] == target){
                    return a[i][j];
                }
            }
        }

        return -1;
    }

                        // finding the value of the array, if the item found output the index \\
    static int[] fun1(int[][] a, int target){
        if(a.length == 0){
            return new int[]{-1,-1};
        }
        for (int i = 0; i < a.length; i++) {
            for (int j = 0; j < a[i].length; j++) {
                if(a[i][j] == target){
                    return new int[]{i,j};
                }
            }
        }

        return new int[]{-1,-1};
    }

                  //  Find max value of the array \\

    static int max(int[][] a) {
        if (a.length == 0) {
            return -1;
        }
        int max = Integer.MIN_VALUE;
        for (int[] ints : a) {
            for (int elements : ints) {
                if (elements > max) {
                    max = elements;
                }
            }
        }

        return max;
    }

                      // Finding the min value of the array \\
    static int min(int[][] a) {
        if (a.length == 0) {
            return -1;
        }
        int min = Integer.MAX_VALUE;
        for (int[] ints : a) {
            for (int elements : ints) {
                if (elements < min) {
                    min = elements;
                }
            }
        }

        return min;
    }

}
