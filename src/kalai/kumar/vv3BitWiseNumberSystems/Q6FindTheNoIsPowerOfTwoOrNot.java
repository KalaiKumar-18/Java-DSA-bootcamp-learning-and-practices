package kalai.kumar.vv3BitWiseNumberSystems;

// Q6. Find the given number is the power of two or not?
// one method is using counter in loop to check if it has only one 1 till n=0
// if it has more than one 1 then it's not the power of two

// next one is simpler method -> 10000 = 1111+1 -> 10000 -> 10010 = 1st is true 2nd is false
//                                                &01111   &01111
//                                                 -----    -----
//                                                   0      100000
//                                                 -----    -----
// hence n&(n-1) = 0 is true else false

public class Q6FindTheNoIsPowerOfTwoOrNot {
    public static void main(String[] args) {
        int n = 0;
//        int count = 0;
//        while(n>0){
//            if((n&(1)) == 1){
//                count++;
//            }
//            n = n>>1;
//        }
//        if(count == 1){
//            System.out.println(" true ");
//        }else{
//            System.out.println(" false ");
//        }



//        if((n&(n-1) )== 0){
//            System.out.println(" True ");
//        }else System.out.println(" False ");




        if(n==0){  // Exception case for n=0
            System.out.println("False");
            return;
        }
        boolean ans = (n&(n-1)) == 0;
        System.out.println(ans);
    }
}
