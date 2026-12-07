package kalai.kumar.Recursions2;

public class Q2SumOfDigits {
    public static void main(String[] args) {
        System.out.println(fun(1342));
        System.out.println(prod(13042));
    }
    static int fun(int n){
        if(n<=0){
            return 0;
        }
        return n%10+fun(n/10);
    }

    static int prod(int n){
        if(n%10==n){
            return n;
        }
        return (n%10)*prod(n/10);
    }
}
