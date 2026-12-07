package kalai.kumar.Recursions2;

public class Q1Factorial {
    public static void main(String[] args) {
        System.out.println(sum(5));
    }
    static int fun(int n){
        if(n==1){
            return n;
        }
        return n*fun(n-1);
    }

    static int fun1(int n){
        if(n<=1){
            return 1;
        }
        return n*fun1(n-1);
    }

    static int sum(int n){
        if(n<=1){
            return 1;
        }
        return n+sum(n-1);
    }
}
