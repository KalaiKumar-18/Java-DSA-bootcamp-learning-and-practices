package kalai.kumar.viiSort;

import java.util.Arrays;

public class BubbleSortingINTRO {
    public static void main(String[] args) {
        // Bubble Sorting is also known as SINKING or EXCHANGE sorting
        // space complexity here is 0(1) i.e. CONSTANT means no extra space required like copying the array
           // etc not required
        // this is also known as INPLACE SORTING Algorithm
        // Time Complexity - Best case is 0(N) - like when the array is sorted and in Worst case it is 0(N^2) - like
           // when the array is sorted in opposite direction like descending but we need ascending
        // Here N means the number of comparisons in simple terms
        // Here as the size of the array is growing, the no.of comparisons is also growing
        // Where the original order is maintained for the values that are equal is known as Stable Sorting
        // where the order is not maintained but sorted is known as Unstable Sorting
        // ex :- 1,2,2,3,4,3 here first 2 is black color and next 2 is red and same for 3 and after sorting the same
          // order id maintained like black first then red is Stable or else Unstable, its like a bag contains color
          // balls with same size
        int[] arr = {-1,-33,99,2,1};
        swap(arr);
        System.out.println(Arrays.toString(arr));
    }

    static void swap(int[] arr){
        boolean swapped; // for time complexity - 0(N) complexity
        // run the steps n-1 times
        for (int i = 0; i < arr.length; i++) { // ith pass
            swapped = false;
            // for each step, max item will come at the last respective index
            for (int j = 1; j < arr.length - i; j++) { // check the value // - i is for stop checking the last
                                         // sorted values of the array after each loop - also for time complexity
                if(arr[j] < arr[j-1]){
                    int temp = arr[j]; //swap condition if the item is smaller than the previous item
                    arr[j] = arr[j-1];
                    arr[j-1] = temp;
                    swapped = true;
                }
            }
            if(!swapped){ // if swapped is false means the swap condition is not ran so
                // which means the array is sorted already and the programme will end bcoz of break condition
                break;
            }
        }
    }
}
