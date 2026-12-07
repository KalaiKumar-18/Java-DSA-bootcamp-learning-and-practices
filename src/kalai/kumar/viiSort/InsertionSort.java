package kalai.kumar.viiSort;

import java.util.Arrays;

// Here we re sorting from the left side, we are inserting the values where it will be ideally ex :- 5,3,1,6
  // here 1st 5 and 3 will be sorted adn becomes 3,5,1,6 then 3,5,1 will be sorted by checking whether 1 is smaller
  // than 5 and 3 then it sorted 1,3,5,6 and checks for 6 and its not smaller so loop breaks and ans found
// Here the i will start from 0 till length-2 and j will be from 1 to i+1
// Time Complexity in the worst case it will be 0(N^2) coz it will compare till length-1 n(n+1)/2 so (n-1)(n-1+1)/2
  // = n(n-1)/2 = n^2-n/2 = n^2 constants adn smaller n will be removed i.e.if n=1000 then0(1000*999)is the comparison
// in best case the time complexity will be 0(N) i.e. if n=1000 then 0(999) is the comparison
// Why insertion sort ? 1.ADAPTIVE-steps get reduced if array is sorted,no.of swaps reduced as compared to bubble sort
// 2.Its stable i.e. stable sort algorithm not unstable
// 3.Used for smaller N - works good when array is partially sorted thats why it takes part in hybrid sorting
  // algorithms i.e.using quick,merge along with some insertion sort
public class InsertionSort {
    public static void main(String[] args) {
        int[] arr = {0,-23,33,2,45};
        insertion(arr);
        System.out.println(Arrays.toString(arr));
    }
    static void insertion(int[] arr){
        for (int i = 0; i < arr.length - 1; i++) { // or i <= arr.length - 2
            for (int j = i+1; j > 0; j--) {
                if(arr[j] < arr[j-1]){
                    swap(arr, j, j-1);
                }else{
                    break;
                }
            }
        }
    }
    static void swap(int[] arr, int a,int b){
        int temp = arr[a];
        arr[a] = arr[b];
        arr[b] = temp;
    }
}
