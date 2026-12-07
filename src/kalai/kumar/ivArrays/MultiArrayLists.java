package kalai.kumar.ivArrays;

import java.util.ArrayList;
import java.util.Scanner;

public class MultiArrayLists {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        ArrayList<ArrayList<Integer>> mlist = new ArrayList<>(3);

        // initialisation
        for (int i = 0; i < 3; i++) {
            mlist.add(new ArrayList<>());  // we are adding array list bcoz initially it was null like none in python
        } // creating individual lists bcoz we are adding individual objects as input

        // input taking from the user
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                mlist.get(i).add(in.nextInt());
            }
        }
        System.out.println(mlist);
    }
}
