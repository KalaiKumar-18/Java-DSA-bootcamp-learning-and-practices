package kalai.kumar.Recursions4;

/*
   ***** Asked in many interview questions like what is it? *****

   Here we will take a PIVOT - choose any element as pivot element after the first pass all the elements smaller
   than the pivot will come on the left hand side of the pivot and larger will come on the right hand side of
   the pivot.
   ***** More points and explanations are in the NOTES *****
 */

import java.util.Arrays;

public class Q3QuickSort {
    public static void main(String[] args) {
        int[] arr = {5,4,3,2,1};
        sort(arr, 0, arr.length-1);
        System.out.println(Arrays.toString(arr));
    }
    static void sort(int[] arr, int low, int hi){
        if(low >= hi) return;
        int s = low;
        int e = hi;
        int mid = s+(e-s)/2;
        int pivot = arr[mid];
        while(s <= e){
            while(arr[s] < pivot){
                s++;
            }
            while(arr[e] > pivot){
                e--;
            }
            if(s <= e){
                int temp = arr[s];
                arr[s] = arr[e];
                arr[e] = temp;
                s++;
                e--;
            }
        }
        sort(arr,low,e);
        sort(arr,s,hi);
    }
}
