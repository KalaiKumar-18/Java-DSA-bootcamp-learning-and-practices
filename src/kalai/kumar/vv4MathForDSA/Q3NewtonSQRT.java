package kalai.kumar.vv4MathForDSA;

// Q3. Find SQRT of any number using Newton Raphson Method
// NOTE:- EXPLANATION IN THE NOTES

public class Q3NewtonSQRT {
    public static void main(String[] args) {
        System.out.println(sqrt(40));
    }
    static double sqrt(double n){
        double x = n;
        double root;
        while(true){
            root = 0.5 * (x + (n / x));
            if(Math.abs(root - x) < 0.5){
                break;
            }
            x = root;
        }
        return root;
    }
}
