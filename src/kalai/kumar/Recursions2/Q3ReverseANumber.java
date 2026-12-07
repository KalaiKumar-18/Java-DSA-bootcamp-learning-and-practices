package kalai.kumar.Recursions2;

public class Q3ReverseANumber {
    public static void main(String[] args) {
        System.out.println(palin2(121));
    }
    static void method1(int n){
        int summ = 0;
        if(n==0){
            return;
        }
        int rem = n%10;
        summ = summ * 10 + rem;
        System.out.print(summ);
        method1(n/10);
    }

    static int sum = 0;
    static void method2(int n) {
        if (n == 0) {
            return;
        }
        int rem = n % 10;
        sum = sum * 10 + rem;
        method2(n / 10);
    }

    static int method3(int n){
        //sometimes you might need some additional variables in the arguments
        // in that case, make additional function like a helper function
        int digits = (int) Math.log10(n)+1;
        return helper(n,digits);
    }
    static int helper(int n, int digits){
        if(n % 10 == n){
            return n;
        }
        int rem = n % 10;
        return rem * (int)(Math.pow(10,digits-1)) + helper(n/10, digits-1);
    }



    static boolean palin(int n){
        return n == rev(n);
    }
    static int rev(int n){
        int digi = (int) Math.log10(n) + 1;
        return help(n, digi);
    }
    static int help(int n, int digi){
        if(n%10 == n) return n;
        int rem = n%10;
        return rem * (int) (Math.pow(10,digi-1)) + help(n/10, digi-1);
    }

    static boolean palin2(int n){
        char[] ch = String.valueOf(n).toCharArray();
        int s = 0;
        int e = ch.length-1;
        while(s<e){
            if(ch[s]==ch[e]){
                s++;
                e--;
            }else{
                return false;
            }
        }
        return true;
    }
}
