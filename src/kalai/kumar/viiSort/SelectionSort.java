package kalai.kumar.viiSort;

import java.util.Arrays;

// Here selecting either the max or min value in the array then placing/replacing it in the correct position is
   // known as selection sorting
// 0(N^2) is the time complexity both in the best and the worst case bcoz it runs n times for finding the max or
   // min value
// its not stable sorting
// it performs well in the smaller lists or arrays
public class SelectionSort {
    public static void main(String[] args) {
        int[] arr = {-1,-100,100,0,3,55};
        selection(arr);
        System.out.println(Arrays.toString(arr));
    }
    static void selection(int[] arr){
        for (int i = 0; i < arr.length; i++) {
            int last = arr.length - i - 1;
            int maxindex = maxin(arr, 0, last);
            swap(arr, maxindex, last);
        }
    }

    static void swap(int[] arr, int first ,int second){
        int temp = arr[first];
        arr[first] = arr[second];
        arr[second] = temp;
    }

    static int maxin(int[] arr, int start, int end){
        int max = start;
        for (int i = start; i <= end; i++) {
            if(arr[max] < arr[i]){
                max = i;
            }
        }
        return max;
    }
}
