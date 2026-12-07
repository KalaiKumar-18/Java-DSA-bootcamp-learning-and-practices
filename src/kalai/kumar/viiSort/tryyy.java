package kalai.kumar.viiSort;

import java.util.ArrayList;
import java.util.List;

// find a missing number from the array of (0,N)
// Asked in amazon interview - here we index = value

// Find all the missing numbers in an array of (1,N)
// Asked in google interview - here index = value-1 and cycle sort can also handle duplicates


public class tryyy {
    public static void main(String[] args) {
        int[] arr = {7,8,9,11,12};
//        fun(arr);
//        System.out.println(Arrays.toString(arr));
//    }
//    static List<Integer> fun(int[] arr){
        int i = 0;
        while(i < arr.length){
            int correct = arr[i] - 1;
            if(arr[i] != arr[correct] ){
                swap(arr, i, correct);
            }else{
                i++;
            }
        }
        List<Integer> ans = new ArrayList<>();
        for (int j = 0; j < arr.length; j++) {
            if(arr[j] != j+1){
                ans.add(j+1);
            }
        }
        System.out.println(ans);
    }
    static void swap(int[] arr, int a, int b){
        int temp = arr[a];
        arr[a] = arr[b];
        arr[b] = temp;
    }
}
