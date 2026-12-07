package kalai.kumar.vv4MathForDSA;


// Q2. Calculate the square root of the number with precision
//  here the time complexity will be 0(log(n))

public class Q2BinarySearchSQRT {
    public static void main(String[] args) {
        int n  = 36;
        int p = 3;
        System.out.printf("%.3f", sqrt(n,p));
    }
    static double sqrt(int n, int p){
        int s = 0;
        int e = n;
        double root = 0.0;
        while(s <= e){
            int m = s + (e - s) / 2;
            if(m * m == n){
                return m;
            }
            if(m * m > n){
                e = m - 1;
            }else{
                s = m + 1;
            }
            //root = s;
        }
//        if(root * root > n){
//            root -= 1;
//        }
        double inc = 0.1;
        for (int i = 0; i < p; i++) {
            while(root * root <= n){
                root += inc;
            }
            root -=inc;
            inc /= 10;
        }
        return root;
    }
}
