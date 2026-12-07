package kalai.kumar.ivArrays;

import java.util.Arrays;

public class intro_arrays {
    public static void main(String[] args) {
        //Scanner in = new Scanner(System.in);
        int rnos = 23;
        // to store multiple roll no.s using arrays

        //syntax of array
        /*
           datatype[] variable_name = new datatype[size]
         */
        int[] rnos1 = new int[5];

        // store directly
        int[] rnos2 = {1,2,3,4,5};
        System.out.println(Arrays.toString(rnos2));

        int[] rnos3; // declaration of array, rnos3 is getting defined in the stack // happens in compile time
        rnos3 = new int[5]; // initialisation : actually here object is created
        // in the memory (Heap) // happens in runtime i.e known as dynamic memory allocation

        String[] arr = new String[5];
        System.out.println(arr[1]); // here the output will be null, which is a special value given to
        //   reference variables by default where we don't give any values to the arrays but this can be
        //   assigned only done in non-primitive datatypes(complex datatypes) like String but not in int etc...

        for(String elements : arr){
            System.out.println(elements);
        }
    }
}

//  the reference variable is stored in the stack memory (int [] arr ) and the object is stored in
//     the heap memory ( {1,2,3,4,5) then the variable is pointing towards the object
//  the arrays values are stored as continuous memory allocation in other languages like c and c++ i.e in
//     ram each cell has its address but in java there is no concept of pointers so we cant get addresses
//     for the cells so the allocation of memory completely depends on the JVM whether it's continuous or not
//     bcoz 1. array objects are in heap 2. heap objects are not continuous 3. dynamic memory allocation i.e
//     memory is allocated during run time, Hence the memory allocation is may not be continuous,
//     and it depends on JVM bcoz all the heap stack memories are in JVM