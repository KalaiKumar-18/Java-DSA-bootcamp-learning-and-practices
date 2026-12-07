package kalai.kumar.viiSort;

// Here we are going to use just 1 loop to get the ans
// But the array should be in the range of 1,N cn be jumbled means the max number should be the length of the array
// ex:- 3,2,4,1,5 length is 5 and max is also 5 in this type we can use cycle sort
// The logic is if the values are at the correct index means the index + 1 is the value like index 2 value is 3
// i.e. the index of a value is value-1, and using this we are placing the values at its ideal place
// time complexity will be n-1 (for swapping values) and n (for checking all the values are in the right place)
  // so 2n-1 constants removed so 0(N)

import java.util.Arrays;

public class CycleSort {
    public static void main(String[] args) {
        int[] arr = {5,4,3,2,1};
        cycle(arr);
        System.out.println(Arrays.toString(arr));
    }
    static void cycle(int[] arr){
        int i = 0;
        while(i < arr.length){
            int correct = arr[i] - 1;
            if(arr[i] != arr[correct]){
                swap(arr, i, correct);
            }else{
                i++;
            }
        }
    }
    static void swap(int[] arr, int first , int second){
        int temp = arr[first];
        arr[first] = arr[second];
        arr[second] = temp;
    }
}
