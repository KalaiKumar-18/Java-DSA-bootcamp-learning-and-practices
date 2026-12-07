package kalai.kumar.ivArrays;

import java.util.Arrays;

public class PassingInFunctions {
    public static void main(String[] args) {
        int[] a = {1,2,3,4,5};
        System.out.println(Arrays.toString(a));
        change(a);
        System.out.println(Arrays.toString(a));
    }
    static void change(int[] str){
        str[0] = 99;
    }
}
          // arrays are mutable in java i.e. the object can be changed but strings are immutable in java \\
