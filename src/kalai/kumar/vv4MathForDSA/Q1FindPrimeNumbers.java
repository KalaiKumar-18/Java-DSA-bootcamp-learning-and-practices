package kalai.kumar.vv4MathForDSA;

// Q1. Find the prime numbers till the given number?
// use the sqr.rt technique plus multiples of prime is not a prime logic and solve the problem
// NOTE:- check in the NOTES for the explanation and the time complexity calculation

public class Q1FindPrimeNumbers {
    public static void main(String[] args) {
        int n = 40;
        boolean[] primes = new boolean[n+1];
        sieve(n,primes);
    }
    static void sieve(int n, boolean[] res){
        for (int i = 2; i*i <= n; i++) {
            for (int j = i * 2; j <= n; j += i) {
                res[j] = true;
            }
        }
        for (int i = 2; i < n; i++) {
            if(!res[i]){
                System.out.print(i+" ");
            }
        }
    }
}
