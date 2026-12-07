package kalai.kumar.vv0Searching;

public class introCODE {
    public static void main(String[] args) {
        int[] a = {12,3,45,6,57,19,-2,-3,1,11};
        int target = 1999;
        int ans = linearfun(a,target);
        System.out.println(ans);
        int ans1 = linearfun2(a,target);
        System.out.println(ans1);
        boolean ans2 = linearfun3(a,target);
        System.out.println(ans2);
    }

    // search in the array : return the index if item found
    // otherwise if item not found return -1
    static int linearfun(int[] a, int target) {
        if(a.length == 0){
            return -1;
        }
        // run a for loop
        for (int index = 0; index < a.length; index++) {
            // check for element at every index if it is = target
            int element = a[index];
            if(element == target){
                return index;
            }
        }
        // this line will execute if none of the return statements above have executed
        // hence the target not found
        return -1;
    }

    static int linearfun2(int[] a , int target){
        if(a.length == 0){
            return Integer.MAX_VALUE;
        }
        // use of enhanced for loop bcoz we are using i and we are returning the value instead of index
        for (int element : a) { // in every element in array a[] run this condition
            if (element == target) { // check target == element
                return element; // return the element instead of index
            }
        }
        return Integer.MAX_VALUE;  // instead of -1 we could also use Integer.MAX_VALUE;
    }

    // search the target and return true or false
    static boolean linearfun3(int[] a, int target){
        if(a.length == 0){
            return false;
        }
        for (int element : a) {
            if (element == target) {
                return true;
            }
        }
        return false;
    }
}
