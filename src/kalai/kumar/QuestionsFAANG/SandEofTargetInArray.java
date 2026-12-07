package kalai.kumar.QuestionsFAANG;

// Q asked in facebook interview \\
// same as ceiling floor small letter problems with some changes
// here we need to print the start and end index of a value in an array like a[] = {1,2,3,4,4,4,5,5,6} here
// target is 4 then the answer is [3,5]
// so we need to do this in 0(log N) time complexity, we need to run binary search 2 times to find the start
// and end of the target in the array, here if we do n times of binary search the time complexity will
// be always 0(log N), bcoz constants are removed like 0( n log N) n is removed it is a constant
// we can also do this in 0(N) time complexity i.e. brute force approach without binary search approach by
// doing for two times forward then backward and return index when they first met with the target

import java.util.Arrays;

public class SandEofTargetInArray {
    public static void main(String[] args) {
        int[] a = {1};
        int tar = 1;
        int[] anss = fun1(a,tar);
        System.out.println(Arrays.toString(anss));  // binary search method - TC = 0(log N)

//        int[] anss = fun(a,tar);
//        System.out.println(Arrays.toString(anss));    // brute force method - TC = 0(N)
    }
    static int[] fun1(int[] a, int tar){
        int[] ans = {-1,-1};
//        int start = search(a,tar,true); // runs binary search until finds the start and so end = mid or ans - 1
//        int end = search(a,tar,false); // runs after searching the start and start = mid or ans + 1
//        ans[0] = start;
//        ans[1] = end;
//        return ans;                  // other version is down

        ans[0] = search(a,tar,true);

        if(ans[0] != -1){                      // this step is to avoid running of end finding condition if start is -1
            ans[1] = search(a,tar,false);
        }
        return ans;
    }

    // check for first occurrence of target
    static int search(int[] a, int tar, boolean findStartIndex ){
        int ans = -1;
    int start = 0;
    int end = a.length - 1;
        while(start <= end) {
        int mid = start + (end - start) / 2;
        if (tar > a[mid]) {
            start = mid + 1;
        } else if (tar < a[mid]) {     //always write tar first and condition </> then the value, good practice
            end = mid - 1;
        }else{
            // potential ans found
            ans = mid;
            if(findStartIndex){
                end = mid - 1;
            }else{
                start = mid + 1;
            }
        }
    }
        return ans;
}


// brute force method to solve the same problem but it takes 0(N) time complexity

static int[] fun(int[] a, int tar){
        int[] answer = {-1,-1};
        int s = a.length - 1;
    for (int i = 0; i < a.length; i++) {
        if(a[i] == tar){
            answer[0] = i;
            break;
        }
    }
    for (int i = s; i >= 0; i--) {
        if(a[i] == tar){
            answer[1] = i;
            break;
        }
    }
    return answer;
}
}
