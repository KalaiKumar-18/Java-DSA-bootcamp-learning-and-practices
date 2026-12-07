package kalai.kumar.vv3BitWiseNumberSystems;

public class Q8FindNoOfSetBitsInANumber {
    public static void main(String[] args) {
//        int n = 7;
//        int count = 0;
//        while(n>0){
//            if((n&1)==1){      // normal 0(n)
//                count++;
//            }
//            n = n>>1;
//        }
//        System.out.println("No. of set bits = "+count);


        int n = 9;
        System.out.println(Integer.toBinaryString(n));
        System.out.println(ans(n));
    }
    static int ans(int n){
        int count = 0;

        while(n>0){
            count++;
            n = n - (n & -n);          // optimal 0(log n)
        }                              // here no.of set bits = no.of iterations

//        while(n>0){
//            count++;
//            n = n & n-1;
//        }

        return count;
    }
}
