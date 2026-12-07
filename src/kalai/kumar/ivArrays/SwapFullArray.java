package kalai.kumar.ivArrays;

import java.util.Arrays;

import static kalai.kumar.ivArrays.SwapArrayUseFunctions.swap;

public class SwapFullArray {
    public static void main(String[] args) {
        int[] arr = {1,2,3,4,5,6,7,8};
        reverse(arr);
        System.out.println(Arrays.toString(arr));
    }
    static void reverse(int[] arr){
        int start = 0;
        int end = arr.length-1;
        while(start < end){
            swap(arr, start, end);  // this is called 2 pointers method used to solve complex problems in few steps
            start ++;
            end --;
        }
    }
}
