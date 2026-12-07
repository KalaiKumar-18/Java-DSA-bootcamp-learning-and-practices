package kalai.kumar.viiSort;


// Find the duplicated one element along with the correct value on that place
// ex:- 1,1,3 here 1 is repeated and 2 should be there so output is [1,2]

import java.util.Arrays;

public class Q3SetMismatch {
    public static void main(String[] args) {
        int[] arr = {1,1};
        int[] ans = cycle(arr);
        System.out.println(Arrays.toString(ans));
    }
    static int[] cycle(int[] arr){
        int i = 0;
        while(i < arr.length){
            int correct = arr[i] - 1;
            if(arr[i] != arr[correct]){
                swap(arr, i, correct);
            }else{
                i++;
            }
        }

        for (int j = 0; j < arr.length; j++) {
            if(arr[j] != j+1){
                return new int[] {arr[j], j+1};
            }
        }
        return new int[] {-1,-1};
    }
    static void swap(int[] arr, int first , int second){
        int temp = arr[first];
        arr[first] = arr[second];
        arr[second] = temp;
    }
}
