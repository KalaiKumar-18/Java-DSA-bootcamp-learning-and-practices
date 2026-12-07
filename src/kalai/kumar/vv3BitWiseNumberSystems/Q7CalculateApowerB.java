package kalai.kumar.vv3BitWiseNumberSystems;

// Q7. Calculate base^power
// we can do in 0(power) like 2^4 = 2*2*2*2
// else we do in 0(log power) i.e. using while loop and breaking the power using bit operator i.e. AND
// then increasing the power exponentially and multiplying them gives the answer
// the base of this solution is 2^4 = 1*2^4+0*2^2+0*2^0 = 16 -> base increasing exponentially and adding to
// the answer only when the bit is 1 else we just increase the base and reducing the last bit from the power.
// ex:- 3^6bse10 -> 3^110base2 -> 3^4*1 + 3^2*1 + 3^0*0 = 729 -> base increases exponentially and the power's bit
// value is also reduced by one in each while loop which gives the answer in 0(log power) time complexity.

public class Q7CalculateApowerB {
    public static void main(String[] args) {
        int base = 3;
        int power = 6;
        int ans = 1;
        while(power > 0){
            if((power&1) == 1){
                ans *= base;
            }
            base *= base;
            power = power >> 1;
        }
        System.out.println(ans);
    }
}
