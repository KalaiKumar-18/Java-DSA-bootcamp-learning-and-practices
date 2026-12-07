package kalai.kumar.Recursions2;

import java.util.Arrays;

public class Q6CheckParanthesis {
    public static void main(String[] args) {
        char[] arr = "((()))".toCharArray();
        System.out.println(check(arr, arr.length));
    }
    // function to check the parenthesis are balanced or not
    static boolean check(char[] arr, int n){
        // base conditions for the recursion
        if(n == 0) return true;
        if(n == 1) return false;
        if(arr[0]==']'||arr[0]==')'||arr[0]=='}') return false;
        // search for the closing bracket of the first opening bracket
        int closing = find(arr[0]);
        int i;
        // count is used to handle the cases like "((()))", we basically need to consider matching closing bracket
        int count = 0;
        for (i = 1; i < n; i++) {
            if(arr[i] == arr[0]){
                count++;
            }
            if(arr[i] == closing){
                if(count == 0){
                    break;
                }
                count--;
            }
        }
        //if we did not find a closing bracket
        if(i == n) return false;
        //if closing bracket is next to the open bracket then remove the matched parenthesis coz no need
        // to check further
        if(i == 1) return check(Arrays.copyOfRange(arr,i+1,n),n-2);
        // if closing brackets was somewhere in middle, then check in the middle part and check in remaining part
        return check(Arrays.copyOfRange(arr,1,i),i-1) && check(Arrays.copyOfRange(arr,(i+1),n),n-i-1);
    }
    static char find(char ch){
        if(ch == '(') return ')';
        if(ch == '{') return '}';
        if(ch == '[') return ']';
        return Character.MIN_VALUE;
    }
}
