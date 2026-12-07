package kalai.kumar.vv6OOPs;

import java.util.Scanner;

public class tyrrr {
    public static void main(String[] args) {
        System.out.println(max(1,2,3));
        System.out.println(prime(29));
        System.out.println(rev("kalai kumar"));
    }
    static int max(int a, int b, int c){
        int max = a;
        if(b > a){
            max = b;
        }
        if(c > a){
            max = c;
        }
        return max;
    }
    static boolean prime(int num){
        for (int i = 2; i < num/2; i++) {
            if(num%i == 0) return false;
        }
        return true;
    }
    static String rev(String s){
//        String rev = "";
//        for (int i = s.length()-1; i >= 0; i--) {
//            rev += s.charAt(i);
//        }
//        return rev;
        StringBuilder sb = new StringBuilder(s);
        return sb.reverse().toString();
    }
}
