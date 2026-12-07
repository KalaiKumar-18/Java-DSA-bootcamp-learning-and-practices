package kalai.kumar.Recursions3;

public class Q3RotatedBinarySearch {
    public static void main(String[] args) {
        int[] arr = {4,5,6,7,8,9,1,2,3};
        //System.out.println(search(arr,8,0,arr.length-1));
        System.out.println(bs(arr,3));
    }
    static int search(int[] arr, int target, int start, int end){
        if(start > end) return -1;
        int mid = start + (end - start) / 2;
        if(arr[mid] == target) return mid;
        if(arr[start] <= arr[mid]){
            if(target >= arr[start] && target <= arr[mid]) return search(arr,target,start,mid-1);
            else return search(arr,target, mid+1,end);
        }
        if(target >= arr[mid] && target <= arr[end]){
            return search(arr,target,mid+1,end);
        }
        return search(arr,target,start,mid-1);
    }

    static int bs(int[] arr, int target){
        int s = 0;
        int e = arr.length-1;
        while(s<=e){
            int m = s+(e-s)/2;
            if(arr[m]==target) return m;
            if(arr[s] <= arr[m]){
                if(target >= arr[s] && target <= arr[m]){
                    e = m - 1;
                }else{
                    s = m + 1;
                }
            }
            else if(target >= arr[m] && target <= arr[e]){
                s = m + 1;
            }
            else{
                e = m - 1;
            }
        }
        if(arr[s] == target) return s;
        else return -1;
    }
}
