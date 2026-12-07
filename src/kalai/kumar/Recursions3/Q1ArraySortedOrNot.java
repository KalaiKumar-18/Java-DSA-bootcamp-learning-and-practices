package kalai.kumar.Recursions3;

public class Q1ArraySortedOrNot {
    public static void main(String[] args) {
        int[] arr = {1,2,3,4,5,6,7,1};
        System.out.println(check(arr));
        System.out.println(sorted(arr,0));
    }
    static boolean check(int[] arr){
        return help(arr, 0);
    }
    static boolean help(int[] arr, int index){
        int n = arr.length-1;
        if(index==n) return true;
        if(arr[index] <= arr[index+1]){
            return help(arr, index+1);
        }
        return false;
    }


    static boolean sorted(int[] arr, int index){
        if(index == arr.length-1) return true;
        return arr[index] < arr[index+1] && sorted(arr, index+1);
    }
}
