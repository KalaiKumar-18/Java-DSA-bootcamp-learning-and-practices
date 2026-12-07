package kalai.kumar.Recursions4;


// Q2. Merge sort
// divide the array into two and sort them separately in the new arrays then merge them into one
// gives the final sorted array

import java.util.ArrayList;
import java.util.Arrays;

public class Q2MergeSort {
    public static void main(String[] args) {
        int[] arr = {8,4,6,7,2,3,1};
//        int[] ans = merge(arr);
        System.out.println(Arrays.toString(arr));
//        System.out.println(Arrays.toString(ans));
        mergesortinplace(arr,0,arr.length);
        System.out.println(Arrays.toString(arr));
    }

    static int[] merge(int[] arr){
        if(arr.length==1) return arr;
        int mid = arr.length/2;
        int[] start = merge(Arrays.copyOfRange(arr, 0, mid));
        int[] end = merge(Arrays.copyOfRange(arr, mid, arr.length));
        return helper(start, end);
    }
    static int[] helper(int[] start, int[] end){
        int[] result = new int[start.length + end.length];

        int i = 0;
        int j = 0;
        int k = 0;

        while(i < start.length && j < end.length){
            if(start[i] < end[j]){
                result[k] = start[i];
                i++;
            }else{
                result[k] = end[j];
                j++;
            }
            k++;
        }
        //it may be possible that one of the arrays is not complete
        //copy the remaining elements
        while(i < start.length){
            result[k] = start[i];
            i++;
            k++;
        }
        while(j < end.length){
            result[k] = end[j];
            j++;
            k++;
        }

        return result;
    }







    static void mergesortinplace(int[] arr, int s, int e){
        if(e-s == 1) return;
        int m = (s+e)/2;
        mergesortinplace(arr, s, m);
        mergesortinplace(arr,m,e);
        mergeinplace(arr, s,m,e);
    }

    static void mergeinplace(int[] arr, int s, int m, int e) {
        int[] mix = new int[e-s];
        int i = s;
        int j = m;
        int k = 0;

        while(i < m && j < e){
            if(arr[i] < arr[j]){
                mix[k] = arr[i];
                i++;
            }else{
                mix[k] = arr[j];
                j++;
            }
            k++;
        }
        while(i < m){
            mix[k] = arr[i];
            i++;
            k++;
        }
        while(j < e){
            mix[k] = arr[j];
            j++;
            k++;
        }

        for (int l = 0; l < mix.length; l++) {
            arr[s+l] = mix[l];
        }
    }
}

//      *****[ FLOW OF THE PROGRAMME IS IN THE NOTES ]*****



