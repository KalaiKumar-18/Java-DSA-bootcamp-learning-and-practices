package kalai.kumar.vv6OOPs.ivAccessControls;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        A obj = new A(10, 10, 10, "kalai");
        // need to do few things
        // 1. access the data members
        // 2. modify the data members
//        ArrayList<Integer> list = new ArrayList<>();
//        list.DEFAULT_CAPACITY; // here ArrayList has many data members private and final which we cant access here.
//        but we can access them (we cna print or change it) via constructor or method within the arraylist clas
//        we cant access the reference of that array/data members directly

        int n = obj.getNum(); // though num is private we can access them via a public constructor within that class
        String s = obj.name; // public can be accessed from anywhere
        int number = obj.num1; // can be accessed anywhere within this package, it's just an
                                // instance variable(default access modifier)
        int number1 = obj.num2; // protected type variable can be accessed anywhere within the package
        // and also can be accessed in the subclass of that class in another package
        System.out.println(obj.num2);
    }
}
