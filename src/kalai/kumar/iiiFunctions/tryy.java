package kalai.kumar.iiiFunctions;

import java.util.Scanner;

public class tryy {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Enter n : ");
        int a = in.nextInt();
        int ans = prime(a);
        System.out.println(ans);
    }
    static int prime(int a){

        // using formula of n*(n+1)/2 \\

        int sum = a * (a + 1)/2;

        // using loop \\

//        int sum = 0;
//        for (int i = 0; i <= a; i++) {
//            sum += i;
//        }

        return  sum;
    }
}
