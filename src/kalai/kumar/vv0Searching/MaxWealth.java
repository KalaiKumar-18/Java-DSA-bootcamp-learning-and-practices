package kalai.kumar.vv0Searching;
// https://leetcode.com/problems/richest-customer-wealth/description/
public class MaxWealth {
    public static void main(String[] args) {
        int[][] a = {{1,2,3},{3,2,1}};
        int ans = fun(a);
        System.out.println(ans);
    }
    static int fun(int[][] a){
        int max = 0;
        for (int i = 0; i < a.length; i++) {
            int sum = 0;
            for (int j = 0; j < a[i].length; j++){
                sum += a[i][j];
            }
            if(sum > max){
                max = sum;
            }
        }
        return max;
    }
}
