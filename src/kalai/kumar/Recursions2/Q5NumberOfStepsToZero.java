package kalai.kumar.Recursions2;

// A5. Find the number of steps taken to make the given number to zero?
// we can solve this by recursion call with helper function coz we can normally have only one argument in the
// function, so here we need add the argument i.e. steps so we use helper function
// divide the number by 2 if it's even or subtract by 1 if it's not even.
public class Q5NumberOfStepsToZero {
    public static void main(String[] args) {
        int n = 14;
        System.out.println(fun(n));
    }
    static int fun(int n){
        return helper(n, 0);
    }
    static int helper(int n, int steps){
        if(n==0) return steps;
        if(n%2 == 0) return helper(n/2, steps+1);
        return helper(n-1, steps+1);
    }
}
