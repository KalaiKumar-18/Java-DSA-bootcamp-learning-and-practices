package kalai.kumar.Recursions;

public class Q1Fibonocci {
    public static void main(String[] args) {
//        for (int i = 0; i < 25; i++) {
//            System.out.println(fiboformula(i));
//        }
        System.out.println(fiboformula(3));
        System.out.println(fibo(3));
    }
    static int fiboformula(int n){
        //return (int) ((Math.pow(((1+Math.sqrt(5)) / 2),n)-Math.pow(((1-Math.sqrt(5)) / 2),n)) / Math.sqrt(5));
        double one = (1+Math.sqrt(5)) / 2 ;
        double two = (1-Math.sqrt(5)) / 2 ;
        return (int) Math.round((Math.pow(one,n) - Math.pow(two,n)) / Math.sqrt(5));
    }
    static int fibo(int n){
        if(n<2) return n; // base condition
        // here it's not the tail recursion
        // coz it's not the last function call, it will call two more function and adds that two values
        // and returns the value as the answer, this adding and returning is not tail recursion
        return fibo(n-1)+fibo(n-2);
    }
}
