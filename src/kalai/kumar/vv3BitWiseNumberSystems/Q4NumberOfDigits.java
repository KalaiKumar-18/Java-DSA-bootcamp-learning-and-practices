package kalai.kumar.vv3BitWiseNumberSystems;

// Q4. Find the number of digits in base b?
public class Q4NumberOfDigits {
    public static void main(String[] args) {
        int n = 10;
        int b = 2;

        int ans = (int) (Math.log(n) / Math.log(b)) + 1;
        System.out.println(ans);
    }
}
