package kalai.kumar.vBinarySearchAlgorithm;

public class OrderAgnosticBS {
    public static void main(String[] args) {
        //int[] a = {-18,-10,-2,0,1,2,3,4,18,45,67,100};
        int[] a = {100,88,66,54,42,12,3,0,-12,-54,-100};
        int target = 100;
        int ans = fun(a, target);
        System.out.println(fun(a, target));
    }
    static int fun(int[] a , int target){
        int start =0;
        int end = a.length - 1;

        // find whether the array is sorted in ascending or descending order
        boolean isAsc = a[start] < a[end]; // simpler code of below boolean isAsc;

//        boolean isAsc;
//        if(a[start] < a[end]){
//            isAsc = true;
//        }else{
//            isAsc = false;
//        }

        while(start <= end){
            // find the middle element
            // int mid = (start + end) / 2;  // might be possible that (start + end) exceeds the range of int in java
            // so we tweak the formula a bit to avoid that but both formulas are the same
            int mid = start + (end - start) / 2; // s+(e-s)/2 => 2s+e-2/2 => (there 2s-s = s) s+e/2

            if(a[mid] == target){
                return mid;
            }

            if(isAsc){
                if(target < a[mid]){
                    end = mid - 1;
                }else{
                    start = mid + 1;
                }
            }else{
                if(target > a[mid]){
                    end = mid - 1;
                }else{
                    start = mid + 1;
                }
            }
        }
        return -1;
    }
}
