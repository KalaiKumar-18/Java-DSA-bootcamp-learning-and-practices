package kalai.kumar.vv5Bactracking;

import java.util.Arrays;

public class Q10DivisibleSubsetCodeChef {
//    //Q.Find the no.of ways in which x can be equal to the n power of natural numbers like x=13 - n=2 - 2^2 + 3^2 = 13
//    public static void main(String[] args) {
//        int x = 13;
//        int n = 2;
//        System.out.println(countways(x,n,1));
//    }
//    static int countways(int x, int n, int num){
//        int value = (int) Math.pow(num,n);
//        if(value == x) return 1;
//        if(value > x) return 0;
//        return countways(x-value, n, num+1) + countways(x, n, num+1);
//    }

//Q10. Find the subsets of an array in which the sum of the elements in the subset is divisible by the length of array
    public static void main(String[] args) {
        int T = 1;
        int n = 3;
        int[] a = {4,6,10};
        int[] pos = new int[n];
        Arrays.fill(pos,-1);
        while(T > 0){
            int sum = 0;
            for (int i = 0; i < n; i++) {
                sum = (sum + a[i]) % n;
                if(sum == 0){
                    System.out.println(i+1);
                    for (int j = i; j <= i + 1; j++) {
                        System.out.println(j + " ");
                    }
                    System.out.println();
                    break;
                }
                if(pos[sum] != -1){
                    int prev = pos[sum];
                    System.out.println(i-prev);
                    for (int j = prev+2; j <= i + 1; j++) {
                        System.out.println(j + " ");
                    }
                    System.out.println();
                    break;
                }
                pos[sum] = i;
            }
            T--;
        }
    }
}
