package kalai.kumar.vv0Searching;

public class intro {
    public static void main(String[] args) {
        int[] a = {1,2,3,4,5,6,7,8};
        // Q. find whether 5 exists in the array or not \\
        // can be done by using foreach loop or by using index numbers
        // here we are going to use search in for loop and iterate it to get answer
        // in search if value not found it returns -1 i.e. value not found \\
        // TIME COMPLEXITY => if there are 1 lak elements in the array and we should search
          // for a number in that array if the number falls in the 0th index which is the best
          // case and worst case 0(n) - n is length of an array it will be in the 1 lakth element
          // in this there will be only one comparison for the best case 0(1)
        // Here in search the time complexity is CONSTANT bcoz whether the array has 200 elements
          // or 1 lak elements but in the best case the comparison will happen only one time
          // i.e. known as CONSTANT TIME COMPLEXITY
        // In worst cases - if the target value not found then it will make comparison of all the
          // elements in the array and it will say the value is not found
          // Here in best case the time taken is 0 ms but in worst case it takes 1 lak or 200 ms
             // as per the length of the array
        // As the size od the input is growing and how my time is growing is called as TIME COMPLEXITY
        // if 1 element takes 1 ms and 200 takes 200 ms and 1 lak takes 1 lak ms then this is
            // called as LINEAR TIME COMPLEXITY
        // this time complexity is represented in graph

    }
}
