package kalai.kumar.vBinarySearchAlgorithm;

public class intro {
    public static void main(String[] args) {
        int[] a = {1,2,3,4,5,6,7,8,9};

 // here in a[] 8 indices mid will be 4th index and its value is 5

        // in linear search the worst case can be n no.of comparisons to avoid this we use binary search method
        // how to use binary search =>
        // 1. sort an array either ascending(increasing) or descending(decreasing) order lets take ascend order here
        // 2. find the middle index and its value
        // 3. if target element is > middle value then search in the right or else on the left side of the mid-value
        // 4. if the target element == mid-value then answer is the mid-value
        // we should repeat this 2 -4 process until we find the target element
        // if the start point index is greater than the end point index then return item not found
            // because the element will not be in the array
        // If the order is descending then the process is same but change the conditions in if condition vice versa

        // In binary search the best time complexity is CONSTANT like in linear search [ 0(1) ]
        // the worst case tim complexity in binary search is 0(log N), in linear search 0(N)
        // breaking an array n times N/2^0 - N/2^1 - N/2^2 - N/2^3 .... - 1 and then how we get the final 1
            // 1 = N/2^k here k is the level of breaking starts from 0 to k until breaks to last index
            // 1 = N/2^k => N = 2^k => log(N) = log(2^k) => log N = k log 2 => k = log N/log 2 => k = log base 2 N
            // Hence worst time complexity is log N (constants are removed in space & time complexities)
              // ( N is no.of index in an array)

    }
}
