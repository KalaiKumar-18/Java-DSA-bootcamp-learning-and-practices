package kalai.kumar.vBinarySearchAlgorithm;

public class CodeBinarySearch {
    public static void main(String[] args) {
        int[] a = {-18,-10,-2,0,1,2,3,4,18,45,67,100};
        int target = -118;
        int ans = fun(a,target);
        System.out.println(ans);
    }
    static int fun(int[] a, int target){
        int start =0;
        int end = a.length - 1;
        while(start <= end){
            // find the middle element
            // int mid = (start + end) / 2;  // might be possible that (start + end) exceeds the range of int in java
            // so we tweak the formula a bit to avoid that but both formulas are the same
            int mid = start + (end - start) / 2; // s+(e-s)/2 => 2s+e-2/2 => (there 2s-s = s) s+e/2

            if(target < a[mid]){
                end = mid - 1;
            }else if(target > a[mid]){
                start = mid + 1;
            }else{
                return mid; // i.e. answer is found
            }
        }
        return -1; // return this if target element is not in the array
    }
}

           // if we don't know whether the array is sorted in ascending or descending order,
// the best way to find is use if condition of whether the start index value is > or < end index value
// if it is > then descending(decreasing) order else ascending(increasing) order
