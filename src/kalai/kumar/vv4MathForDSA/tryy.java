package kalai.kumar.vv4MathForDSA;

public class tryy {
    public static void main(String[] args) {
//        armstrong(371);
//        System.out.println(excelcol(28));
        System.out.println(climbStairs2(8));
    }

    static void armstrong(int n) {
        int duplicate = n;
        int sum = 0;
        while (duplicate > 0) {
            int temp = duplicate % 10;
            sum += temp * temp * temp;
            duplicate /= 10;
        }
        if (sum == n) {
            System.out.println("True");
        } else {
            System.out.println("False");
        }
    }

    static String excelcol(int n) {
        StringBuilder res = new StringBuilder();
        while (n > 0) {
            n--;
            char ch = (char) ('A' + n % 26);
            res.append(ch);
            n /= 26;
        }
        return res.reverse().toString();
    }

    static int climbStairs(int n) {
        if (n <= 2) return n;
        int prev1 = 2; // ways to climb 2 steps
        int prev2 = 1; // ways to climb 1 step
        for (int i = 3; i <= n; i++) {
            int curr = prev1 + prev2;
            prev2 = prev1;
            prev1 = curr;
        }
        return prev1;
    }

    static int climbStairs2(int n) {
        int[] num=new int[n+1];
        return rec(n,num);
    }
    static int rec(int n, int[] num){
        if(n==1||n==2) return n;          // 0(n) 0(n) time&space complexity
        if(n<=0) return 0;
        if(num[n]!=0) return num[n];
        num[n]=rec(n-1,num)+rec(n-2,num);
        return num[n];
    }
}
