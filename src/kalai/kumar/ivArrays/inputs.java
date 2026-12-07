package kalai.kumar.ivArrays;

import java.util.Arrays;
import java.util.Scanner;

public class inputs {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int[] arr = new int[5];


        // arrays for primitives
        
//        arr[0] = 1;
//        arr[1] = 11;
//        arr[2] = 2;   // input giving manually
//        arr[3] = 22;
//        arr[4] = 3;
//        System.out.println(arr[3]);
//        System.out.println(arr[5]); // index out of bound error
        
        // input giving using for loop \\
        for (int i = 0; i < arr.length; i++) {  // input using for loop
            arr[i] = in.nextInt();
        }
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");    // printing output using for loop
        }
        for (int j : arr) { // for(datatype reference variable : in array) // for every element in array print element
            System.out.print(j + " ");   // using for each loop method to print output
        }  // here j represents the element of array

        System.out.println(Arrays.toString(arr)); // easier and best way to print arrays


        // arrays of objects

        String[] str = new String[5];
        for (int i = 0; i < str.length; i++) {
            str[i] = in.next();
        }
        System.out.println(Arrays.toString(str));

//        for(String a : str){            // enhanced for loop to print output
//            System.out.print(a + " ");
//        }

        // modify

        str[1] = "kalai";
        System.out.println(Arrays.toString(str));
    }
}
