package kalai.kumar.vv4MathForDSA;

// Is the number is prime or not can be solved by checking every number smaller than the given number
// whether dividing the number or not
// but this method has 0(n) time complexity
// if we just check the numbers till the square root of the given number reduces the complexity to 0(sqr rt(n))
// ex:- 16 -> 4*4 -> so checking with the numbers smaller than 4 like 2 and 3 is enough to find the answer
// instead from 2 to 15.

public class Intro {
    public static void main(String[] args) {
        int n = 20;
        for (int i = 1; i <= n; i++) {
            System.out.println("Is " + i + " prime " + isPrime(i));
        }
    }
    static boolean isPrime(int n){
        if(n<=1){
            return false;
        }
        int c = 2;
        while(c*c <= n){  // c <= sqr.root(n) -> c * c <= n -> squaring on both sides
            if(n%c == 0){
                return false;
            }
            c++;
        }
        return true;
    }
}

// here the complexity of the code is 0(n * sqr.rt(n))