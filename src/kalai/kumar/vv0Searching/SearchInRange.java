package kalai.kumar.vv0Searching;

public class SearchInRange {
    public static void main(String[] args) {
        int[] a = {1,2,3,4,5,6,7,8,9};
        int target = 1;
        int ans = linearfun(a,target,2,5);
        System.out.println(ans);
    }
    static int linearfun(int[] a, int target, int start, int end) {
        if(a.length == 0){
            return -1;
        }
        // run a for loop
        for (int index = start; index <= end; index++) { // index <= end bcoz end is an index so we should include it in the loop
            // check for element at every index if it is = target
            int element = a[index];
            if(element == target){
                return element;
            }
        }
        return -1;
    }
}
