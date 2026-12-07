package kalai.kumar.vv3BitWiseNumberSystems;

public class Q1UniqueValue {
    //Q1. Find the unique element in the array that's not repeated?
    // XOR all the numbers - duplicates will be zeroed and unique element remains
    public static void main(String[] args) {
        int[] arr = {2,3,3,4,2,6,4};
        System.out.println(ans(arr));
    }
    static int ans(int[] arr){
        int unique = 0;
        for(int n : arr){
            unique ^= n;
        }
        return unique;
    }
}
