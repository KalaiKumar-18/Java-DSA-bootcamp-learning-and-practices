package kalai.kumar.iiiFunctions;

import java.util.Scanner;

public class Questions {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
//        int n = in.nextInt();

        // 1. find the number is prime or not
//        boolean ans = isPrime(n);

        // 2. find the number is armstrong number or not
//        boolean ans = isarmstrong(n);

        // 3. find all the 3 digit armstrong numbers
        for (int i = 100; i < 1000 ; i++) {
            if(isarmstrong(i)){
                System.out.print(i + " ");
            }
        }
//        System.out.println(ans);
    }


    // 1. is n is prime number
    static boolean isPrime(int n){
        if(n<=1){
            return false;
        }
        int c = 2;
        while(c * c <= n){
            if(c*c % n == 0){
                return false;
            }
            c++;
        }
//        if(c*c > n){
//            return true;     // both the return and if statement is same but return is simplified
//        }
//        return false;
        return c * c > n;
    }

    // 2. is n is an armstrong number or not ex: 153 -> 1 cube + 5 cube + 3 cube = 153

    static boolean isarmstrong(int n){
        int og = n;
        int sum = 0;
        while (n > 0){
            int rem = n % 10;
            n = n/10;
            sum = sum + rem*rem*rem;
        }
        return sum == og;
    }

}
