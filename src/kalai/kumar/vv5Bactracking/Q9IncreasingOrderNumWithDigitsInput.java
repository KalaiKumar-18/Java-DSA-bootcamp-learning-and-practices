package kalai.kumar.vv5Bactracking;

import java.util.ArrayList;
// Q. Increasing order numbers print with input includes the number of digits
public class Q9IncreasingOrderNumWithDigitsInput {
    public static void main(String[] args) {
        int n = 2;
        ArrayList<Integer> list = new ArrayList<>();
        if(n==1) list.add(0);
        solve(n,0,0,list);
        System.out.println(list);
    }
    static void solve(int n, int digit, int num, ArrayList<Integer> list){
        if(n == 0){
            list.add(num);
            return;
        }
        for (int i = digit+1; i <= 9; i++) {
            solve(n-1, i, num*10+i, list);
        }
    }
}
