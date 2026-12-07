package kalai.kumar.vv3BitWiseNumberSystems;

// Q5. Find the nth row sum of the pascal's triangle?
// how we can solve this - using a standard fact of pascal's triangle i.e. sum of each row = 2^n
// then sum of the nth row will be 2^n-1
// how we can use this is in bitwise operators -> using << i.e. 1<<n-1 = gives 2^n = answer

public class Q5FindnthRowSumOfPascalTrinagle {
    public static void main(String[] args) {
        int[][] arr = {
                {1},
                {1,1},
                {1,2,1},
                {1,3,3,1},
                {1,4,6,4,1}
        };
        int n = 5;
        System.out.println((1<<n-1));
    }
}
