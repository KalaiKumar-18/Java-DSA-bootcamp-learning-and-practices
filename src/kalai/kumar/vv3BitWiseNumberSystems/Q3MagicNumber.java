package kalai.kumar.vv3BitWiseNumberSystems;

// Q3. Find the nth magic number?
// ex:- 0001 - 5^1*1 - 5
//      0010 - 5^2*1 - 25 ... goes on, find this for the nth number
/*
   ex:- find the magic number for n=6
        (6)base10 -> (00000110)base2
        first take the right most value and find the magic number of it
        0 -> 5^1*0 = 0
        then ignore that value by (n>>1)
        then take the last right value as done before
        1 -> 5^2*1 = 25
        then do the same ignore and take the last value
        1 -> 5^3*1 = 125
        then everything is zero, so add the answers i.e. 0+25+125 = 150 is the magic number
 */

// Question asked in Amazon interview

public class Q3MagicNumber {
    public static void main(String[] args) {
        int n = 5;
        int result = 0;
        int base = 5;
        while(n>0){
            int last = n & 1;          // here the complexity is 0(logN)
            n = n>>1;
            result += last * base;
            base *= 5;
        }
        System.out.println(result);
    }
}


/*
   How to find the number of digits in the base?
   i.e. (6)base10 -> (110)base2 -> 3 digits in binary
   how to get this 3
   we can do this by running a while loop with counter until the value becomes =0
   but there is a formula for this -> *****( READ IN NOTES and IN NEXT QUESTION NUMBER 4 )*****
 */