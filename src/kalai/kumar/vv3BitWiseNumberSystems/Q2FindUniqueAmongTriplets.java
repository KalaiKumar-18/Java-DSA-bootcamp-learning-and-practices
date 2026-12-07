package kalai.kumar.vv3BitWiseNumberSystems;

// Q2. Find the ith bit of a number?
// like 10011010 - here the 5th bit from the right side is 1 - how we can get it?
// using AND operation of this number with MASK number like 00010000 - with n-1 zeroes - how to get this MASK?
// by using left shift operator - 1<<(n-1) - gives the required MASK value - 10000.
// hence the answer is n&(1<<(n-1)).

/*
   Q3. Set the ith bit of a number.
   turn the 5th bit into 1 if its 0, if its 1 keep it as 1.
   done with using MASK value OR with the number. 10011010 OR 00010000 - 10011010.
 */

/*
   Q4. Reset the ith bit of a number
   turn 5th bit to 0 if its 1 or keep it as 0 itself if its already 0.
   done by AND 11101111 with the number 10011010 - changes it to 10001010.
   how to get this MASK value?
   complement the previous MASK value 00010000 - 11101111 - i.e. !(1<<(n-1)).
 */

/*
   Q5. Find the position of the right most set bit?
   set bit - means the 1 value - the first occurrence of the 1 from right.
   ex:- 10110110 - here the answer is 2 - from the right second position is the first set bit.
   how to get the answer? - a1b - left of set bit/set bit/right of set bit - !(a) 1 b -> -n=!(a)1b -> n&(-n)
   is the answer.
   how we got -n=!(a)1b, i.e. negative of a binary number.

   NEGATIVE OF A NUMBER IN THE BINARY FORM -> 1 byte = 8 bits -> this is how the memory storage of 1s and 0s work
   ex:- value 10 stored in bits as 00001010 from right 4 bits are the value 10, rest are fillers and the left most
   bit is known as Most Significant Bit like the Least Significant Bit in the right most position.
   That MSB defines the value is positive or negative -> if its 1 - negative, 0 - positive.
   In other data type like Integer, which has 4 bytes i.e. 32 bits in this the MSB also defines the number is
   +ve or -ve, the rest all 7 or 31 bits represents the value of the number. Using this we can find range of the number
   i.e. the max and min value that can be stored.
   Steps -> 1. (i) - take complement of the number.
               (ii) - add 1 to it.
               this 2 steps is also known as 2's complement method.
        (10)base10 - (00001010)base2 stored in 1 byte
        1. complement it - 11110101
        2. add 1 to it       1
                       11110101
                      +       1
                       11110110 - (1+1 is 2 i.e. 10 i.e. (2)base10 is (10)base2 and 1 is carried over to the 2nd position)
                       87654321
   This (11110110)base2 is the (-10)base10.
   Why we use this two steps to get the -ve of the number - *****( see in the notes )*****

   RANGE OF THE NUMBER:-
   1 byte = 8 bits
   in that each bit either 1 or 0 can be stored - means 2*,2*,... 8 times => 2^8 = 256 so we can store 256
      unique numbers in 1 byte
   But what is the actual number - we know MSB is the indicator of the number is -ve or +ve
      so actual number stored in bits = n-1 if n is the total bit
      so 1 byte = 7 bits is for storing the actual number, hence total I can make from the 7 bits is 2^7
      i.e. 128. so, 128 +ve numbers + 128 -ve numbers = but 0 is also there so in total 257 numbers.
      so we should -1 from the +ve 128 numbers, -128 to 127 = 256 total numbers.
      Why we should -1 from the +ve 128, why not from -ve 128 coz -0 is also 0 i.e. 000000000 - 11111111 !(0)
      then add 1 to it 1111111 + 00000001 = 100000000 -> 9 bits and 1 is removed, 00000000 -> 0 = -0
   Formula to find the range:-
      for n bits
      -2^(n-1) to 2^(n-1) - 1
      by this formula we can find the range of any data types and any bytes.
*/



// Q2. Find the unique value among in the array where every other numbers are triplets?
// every number is 3 times repeated so its set bit will also be repeated 3 times, so the total of set bits % 3 will
//   give the answer i.e. which is %3 = 1 and those set bit will give the value of the unique number

/*
    here we can solve this using -> 00000010
                                    00000010
                                    00000011
                                    00000010
                                    00000100     run a loop from 1 to 8 or 32 and make each one as mask by 1<<i
                                    00000100        then do AND if results 1 count them like 6,7,4
                                    00000111        then modulo them with 3 to get the final answer
                                    00000111        do this using OR of i and result(0 initially) -> gives
                                    00000100        first 0th position value then goes on until the loop ends
                                    00000111        use %3 as condition for the second for loop
                                    --------        then use the OR condition in the body of the second loop
                                    00000674
                                    --------
                                   %       3
                                    --------
                                    00000011 - (3)base10 - we got the answer
 */
public class Q2FindUniqueAmongTriplets {
    public static void main(String[] args) {
        int[] arr = {2,2,3,2,4,4,7,7,4,7};
        int result = 0;
        for (int i = 0; i < 32; i++) {
            int bitsum = 0;
            for (int num : arr) {
                if((num&(1<<i))!=0){
                    bitsum++;
                }
            }
            if(bitsum %3 != 0){
                result = result | (1<<i);
            }
        }
        System.out.println(" The ans : " + result);
    }
}
