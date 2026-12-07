package kalai.kumar.vv6OOPs.viiiCollections;

import java.util.*;

public class Main {
    public static void main(String[] args) {
        List<Integer> list = new ArrayList<>();
        List<Integer> list2 = new LinkedList<>();
        // both linked list and arraylist are the child class of list which extends the interface collections
        // which contains abstract methods, we will use as per our needs with the child classes
        list2.add(1);
        list2.add(11);
        list2.add(111);
        list2.add(1111);
        System.out.println(list2);

        // vector vs arraylist - multiple threads can access arraylist at a time so it's non synchronized
        // only one thread can access the vector the other threads should wait until one finishes its process
        // so it is synchronized
        // arraylist is faster - recommended to use. Other than this both are same
        List<Integer> vector = new Vector<>();
        vector.add(1);
        vector.add(11);
        vector.add(111);
        vector.add(1111);
        System.out.println(vector);

        // enums are group of variables that we can't change, it's like constants

    }
}
