package kalai.kumar.ivArrays;

import java.util.ArrayList;
import java.util.Scanner;

public class ArrayLists {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
              //  syntax  \\
        ArrayList<Integer> list = new ArrayList<>(5); // initial capacity is 5 but we also add more than that
        // here ArrayList list = new ArrayList(); is also correct
        // but this is a good practice
        // here the datatype is String, and we cannot give primitives instead we should give rapper classes
        // like ArrayList<Integer> which represents int
        // not mandatory to enter the datatype in new ArrayList<>();

//        list.add(24);
//        list.add(33);
//        list.add(44);
//        list.add(55);
//        list.add(66);
//        list.add(77);

//        System.out.println(list.contains(66)); // checks the value is there in the array or not
//        System.out.println(list);
//        list.set(0,22);  // replaces/updates a value in the array
//        System.out.println(list);
//        list.remove(2); // removes an index from the array
//        System.out.println(list);

        // taking input \\

        for (int i = 0; i < 5; i++) {
            list.add(in.nextInt());
        }
        for (int i = 0; i < 5; i++) {
            System.out.println(list.get(i)); // pass index here, list[index] won't work here
        }      // get() is to get the output
        System.out.println(list);
    }
}
