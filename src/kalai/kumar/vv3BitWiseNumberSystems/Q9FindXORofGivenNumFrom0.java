package kalai.kumar.vv3BitWiseNumberSystems;


/*
   Q9. Find the XOR of given number from 0?
   solve by seeing the pattern of XOR from 0 to 8
   i.e. 1 -> 1, 2 -> 3, 3 -> 0, 4 -> 4, 5 -> 1, 6 -> 7, 7 -> 0, 8 -> 8,... pattern repeats after every 4 values
   hence, if n%4 = 0 -> answer is n
             n%4 = 1 -> answer is 1
             n%4 = 2 -> answer is n+1
             n%4 = 3 -> answer is 0
 */



/*
   Q9[Q2]. Find XOR from a to b?
   same logic from previous question with slight change in final step
   i.e. take xor of 9 and xor of 0 to 2 ( i.e. 3-1 coz 3 - 9 we need answer) then xor the both 9 and 0 to 2
   we will get the final answer
   here the xor 9 includes 0 to 2 xor, we are just cancelling them out using xor operator
 */


public class Q9FindXORofGivenNumFrom0 {
    public static void main(String[] args) {
        int n = 4;
        System.out.println(xor(n));

        int a = 3;
        int b = 9;
        System.out.println(xor(b) ^ xor(a-1));

        // just for check, it gives time limit exceeded error for larger numbers
        int ans = 0;
        for (int i = a; i <= b; i++) {
            ans ^= i;
        }
        System.out.println(ans);
    }
    static int xor(int n){
        if(n%4 == 0) return n;
        if(n%4 == 1) return 1;
        if(n%4 == 2) return n+1;
        return 0;
    }
}
