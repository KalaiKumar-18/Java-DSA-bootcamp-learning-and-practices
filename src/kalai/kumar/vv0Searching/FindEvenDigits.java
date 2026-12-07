package kalai.kumar.vv0Searching;

import java.util.Arrays;

public class FindEvenDigits {
    public static void main(String[] args) {
        int[] a = {12,345,2,6,7896};
        String[] b = new String[a.length];
        for (int i = 0; i < a.length; i++) {
            b[i] = String.valueOf(a[i]);
        }
        System.out.println(Arrays.toString(b));

        System.out.println(fun(b));

        System.out.println(fun1(a));   // effective way to solve this problem \\

        System.out.println(digits(0));

        System.out.println(digits1(0));  // effective digit function \\
    }
    static int fun(String[] a){
        int len = 0;
        int count = 0;
        for (String s : a) {
            len = s.length();
            if (len % 2 == 0) {        // enhanced for each loop of below for loop \\
                count++;
            }
        }

        /*
           for (int i = 0; i < a.length; i++) {
            len = a[i].length();
            if(len % 2 == 0){
                count++;
            }
        }
         */

        return count;
    }

    static int fun1(int[] num){
        int count = 0;
        for (int i = 0; i < num.length; i++) {
            if(even(num[i])){
                count++;
            }
        }
        return count;
    }

    static boolean even(int num){
        int evenornot = digits(num);
        return evenornot % 2 == 0;   // shortcut of below condition \\
        /*
            if(evenornot % 2 == 0){
            return true;
        }
        return false;
         */
    }

    static int digits(int num){
        if(num < 0){
            num = num * -1;
        }
        if(num == 0){
            return 1;
        }
        int count = 0;
        while(num > 0){
            count++;
            num = num / 10;
        }
        return count;
    }


                   // easiest and fastest way to get digits - we will see in number systems \\

    static int digits1(int num){
        if(num < 0){
            num *= -1;
        }
        if(num == 0){
            return 1;
        }
        return (int)(Math.log10(num)) + 1;
    }
}                   // 1:04:10
