package kalai.kumar.Recursions;

import java.util.Arrays;

public class Tryyy {
    public static void main(String[] args) {
        int[] arr = {1,2,3,4,5};
        fun(arr);
    }
    static void fun(int[] arr){
        if(arr.length<1) return;
        int[] temp = new int[arr.length-1];
        for (int i = 0; i < arr.length-1; i++) {
            int a = arr[i]+arr[i+1];
            temp[i]=a;
        }
        fun(temp);
        System.out.println(Arrays.toString(arr));
    }
}
