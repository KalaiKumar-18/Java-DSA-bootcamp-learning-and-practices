package kalai.kumar.vv3BitWiseNumberSystems;

/*
  Bit-wise Operators
 1. AND - Both should be true. When you AND 1 with any number, that number digits remain the same.
 2. OR - Any one should be true at least.
 3. XOR (exclusive OR) - only one should be true. When you XOR 1 with any number, you will get the
    complement(opposite) of that number. XOR 0 with any number, the number will be the ans. XOR number
    with the same number, you will get 0 as ans.
 4. Complement(~) - Gives opposite of the number.
 */

/*
   Number Systems
 1. Decimal - 0,1,2,....,9 - Base:-10 - (345)base10 (10)base10
 2. Binary - 0 & 1 - Base:-2 - (10)base10 is (1010)base2, (7)base10 is (111)base2
 3. Octal - 0,1,2,...,7 - Base:-8 - decimal - 0,1,..,7,8,9,10,...,17,18,19,20,.. in
                                    octal - 0,1,2,...,7,10,11,...,17,20,... i.e. (9)base10 - (11)base8
 4. Hexadecimal - 0,1,2,..,9,A,B,C,..,F - Base:-16 - (10)Base10 is (A)base16
 */

/*
    Conversions
 1. Decimal to base b - Q1. like convert 17 base10 to base2 - divide 17 by base value 2 and write
    remainders in opposite, it will be 1,0,0,0,1 - is the binary base 2 of 17 - (10001)base2.
    Q2. (17)base10 to (?)base8 - 17 divide by 8 - 1 and 2 are the remainders - (21)base8.
 2. Any base to decimal - Multiply and add the power of base with digits - Q1. (1001)base2 to (?)base10
    2^0 * 1 + 2^1 * 0 + 2^2 * 0 + 2^3 * 0 + 2^4 * 1 (start from left of base2) = 1+0+0+0+16 = 17 = (17)base10.
    Q2. (21)base8 to (?)base10 - 2 * 8^1 + 1 * 8^0 = 16 + 1 = 17 = (17)base10.
    Q3. base2 to base8 - convert base2 to decimal base10 and then to base8 is the answer.
 */

/*
    Continuing Operators
 5. Left Shift(<<) - (10)base10 - (1010)base2 << 1 - (10100)base2 - 1 * 2^4 + 0 * 2^3 + 1 * 2^2 + 0 * 2^1 + 0 * 2^0
    = 16 + 0 + 4 + 0 + 0 = 20 - (20)base10 so (( a << 1 = 2a )). General point - a << b = a * 2^b -> 2<<4=2*2^4.
 6. Right Shift(>>) - (0011001)base2 >> 1 -> (001100)base2, NOTE:- In all number systems the left side zeroes
     is equal to zero so we can ignore it (0011001) - (11001).
     General point :- a >> b = a/2^b.
 */
public class Intro {
    //Q1. find a given no. n is odd or even?
    // POINT:- every number is calculated in binary form internally
    /*
       NOTE:- (10011) - right most 1st value will be *2^0, rest all will be *2^1,2,... - it will always be even,
                        so if the right most is 1 the number will be odd else even. i.e. 2^0 place == 1 is odd
                        else even.
       If we AND 1 with any number will give the number itself so n AND 1 == 1 is odd else even.
       i.e. 100101 / 000001 = gives the right last value i.e. 1 so odd

       NOTE:- that last right value is known as LEAST SIGNIFICANT BIT - LSB.
     */
    public static void main(String[] args) {
        int n = 2;
//        if ((n & 1) == 1) {
//            System.out.println(" Odd ");
//        } else {
//            System.out.println(" Even ");
//        }
        System.out.println(check(n));
    }
    static boolean check(int n){
        return (n&1)==1;
    }
}
