package kalai.kumar.Recursions;

public class Q2BinarySearchRecursion {
    public static void main(String[] args) {
        int[] arr = {1,2,3,5,77,89,100};
        int target = 10;
        System.out.println(search(arr,target,0,arr.length-1));
    }
    static int search(int[] arr, int target, int s, int e){
        if(s>e) return -1;
        int mid = s+(e-s)/2;
        if(arr[mid]==target) return mid;
        if(arr[mid]>target) return search(arr,target,s,mid-1); // if there is a return type in the function
        // then here must there be a return of same type like int means int not array or anything else
        return search(arr,target,mid+1,e);
        // return is important for the final answer to travel through the function calls to reach the main
        // function and print the output if no return there will be no output
    }
}
