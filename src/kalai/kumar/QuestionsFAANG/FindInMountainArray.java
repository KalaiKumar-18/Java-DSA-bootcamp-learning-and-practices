package kalai.kumar.QuestionsFAANG;

// same formulas but 3 basic things to find
// find the peak element of the array
// Binary search in ascending array
// if not found binary search in the descending array

public class FindInMountainArray {
    public static void main(String[] args) {
        int[] a = {1,7,13,21,27,35,26,20,12,2};
        int tar = 2;
        int peak = fun(a);
        int firsttry = fun2(a,tar,0,peak);
        if(firsttry != -1){
            System.out.println(firsttry);
        }// try to search in second half
        else{
            int sectry = fun2(a,tar,peak + 1, a.length - 1);
            System.out.println(sectry);
        }
    }
    static int fun(int[] a){
        int start = 0;
        int end = a.length -1;
        while(start < end ){
            int mid = start + (end - start) / 2;
            if(a[mid] > a[mid + 1]){
                end = mid;
            }else{
                start = mid + 1;
            }
        }
        return start;
    }
//    static int fun1(int[] a, int tar,int start, int end){
//        while(start <= end) {
//            int mid = start + (end - start) / 2;
//            if (a[mid] < tar) {
//                start = mid + 1;
//            } else if (a[mid] > tar) {
//                end = mid - 1;
//            }else{
//                return mid;
//            }
//        }
//        return -1;
//    }
    static int fun2(int[] a , int target, int start, int end){
        boolean isAsc = a[start] < a[end];
        while(start <= end){
            int mid = start + (end - start) / 2;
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


