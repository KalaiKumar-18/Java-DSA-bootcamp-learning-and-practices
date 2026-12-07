package kalai.kumar.vv4MathForDSA;

/*
    Q4. Find gcd and lcm -> explanations are in the *****NOTES*****
 */
public class Q4GCDandLCM {
    public static void main(String[] args) {
        System.out.println(gcd1(105,224));
        System.out.println(lcm(2,7));
    }
    static int gcd1(int a, int b){
        if(a == 0){
            return b;
        }
        return gcd1( b % a , a);
    }

    static int lcm(int a, int b){
        return a * b / gcd1(a,b);
    }
}

// REFER THE NOTES FOR THE ALGORITHM AND EXPLANATION