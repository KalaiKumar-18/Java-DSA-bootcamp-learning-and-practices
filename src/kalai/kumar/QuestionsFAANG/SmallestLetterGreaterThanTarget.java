package kalai.kumar.QuestionsFAANG;

// Exact same approach as we did for ceiling and floor but only has 2 difference
// 1. answer should be greater than the target but not equal to target
// 2. wrap around i.e. if the tar is the last element in the array then return ans as the first element in the array

public class SmallestLetterGreaterThanTarget {
    public static void main(String[] args) {
        char[] a = {'c', 'f', 'j'};
        char tar = 'c';
        char ans = fun(a,tar);
        System.out.println(ans);
    }
    static char fun(char[] a, char tar){
        int start = 0;
        int end = a.length - 1;
        while(start <= end) {
            int mid = start + (end - start) / 2;
            if (tar < a[mid]) {
                end = mid - 1;          // always write tar first and condition </> then the value, good practice
            } else{
                start = mid + 1;
            }
        }
        return a[start % a.length];
    }
}
// here we need to wrap up the answer and we also need to return the greatest value not equal to value
// so when the while loop breaks the start value will become the length of the array like here 4 so we need to
// print the value in the 0th index as the answer so why start % length of the array = 0 i.e. a[0]
// if we need 'j' as answer for 'f' target then 2 % 3 = 2, 0 % 3 = 0, 1 % 3 = 1, 3 % 3 = 0