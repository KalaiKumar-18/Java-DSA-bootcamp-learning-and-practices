package kalai.kumar.ivArrays;

import java.util.Arrays;

public class SwapArrayUseFunctions {
    public static void main(String[] args) {
        int[] arr = {1,2,3,4};
        swap(arr, 0,3);
        System.out.println(Arrays.toString(arr));
    }
    static void swap(int[] arr, int a, int b){
        int temp = arr[a];
        arr[a] = arr[b];
        arr[b] = temp;
    }
}
