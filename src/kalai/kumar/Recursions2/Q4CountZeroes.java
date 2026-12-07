package kalai.kumar.Recursions2;

public class Q4CountZeroes {
    public static void main(String[] args) {
//        count0(30204);
//        System.out.println(count);
        System.out.println(count01(302040,0));
        System.out.println(count02(30204));
    }
    static int count = 0;
    static void count0(int n){
        if(n<=0){
            return;
        }
        if(n%10 == 0){
            count++;
        }
        count0(n/10);
    }

    static int count01(int n, int c){
        if(n<=0) return c;
        if(n%10==0) return count01(n/10 , c+1);
        else return count01(n/10, c);
    }


    // special pattern, how to pass value to above calls
    // here co is the answer and that ( return co; ) was called once then its passing the value to rest other
    // calls before it and finally takes it to the main function and prints the answer
    // this is the special example to return same value to above function calls
    static int count02(int n){
        return helper(n,0);
    }
    static int helper(int n, int co){
        if(n<=0) return co;
        int rem = n%10;
        if(rem == 0) return helper(n/10, co+1);
        return helper(n/10, co);
    }
}
