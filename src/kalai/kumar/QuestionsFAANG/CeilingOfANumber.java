package kalai.kumar.QuestionsFAANG;

// Q. Ceiling of a number. Means find the smallest number greater than or equal to the target number.
// ex : t = 15 in an array but there are 14,16,18 so there is no 15 equal no. so the smallest greater no. is 16 ans

public class CeilingOfANumber {
    public static void main(String[] args) {
        int[] a = {2,3,5,9,12,14,16,18};
        int tar = 15;
        int ans = fun(a,tar);
        System.out.println(ans);
    }
    static int fun(int[] a, int tar){

        if(tar > a[a.length-1]){   // explained this if condition in floor coding
            return -1;
        }
        int start = 0;
        int end = a.length - 1;
        while(start <= end) {
            int mid = start + (end - start) / 2;
            if (tar > a[mid]) {
                start = mid + 1;
            } else if (tar < a[mid]) {     //always write tar first and condition </> then the value, good practice
                end = mid - 1;
            }else{
                // ans found
                return a[mid];
            }
        }
        return a[start];
    }
}

// while we can see that if an element is in tha range between the start and end but not having the
// exact target value then at last the while loop will break when start becomes greater than end
// i.e. start = 7 and end = 6 in this case, so we need greater or equal no. of target so the
// value in the index of start i.e. a[7] = 16 is smallest greater no. than the target is the ans
// that's why we use return of start