package kalai.kumar.vv6OOPs.viiGenerics.Cloning;

import java.util.Arrays;

public class Main {
    public static void main(String[] args) throws CloneNotSupportedException {
        Human kalai = new Human(25,"kalai");
//    Human twin = new Human(kalai);

        Human twin = (Human) kalai.clone(); // something in this functions throw some exception so we need to
        // declare throws in the definition of this function
        System.out.println(twin.age + " " + twin.name);
        System.out.println(Arrays.toString(twin.arr));
        twin.arr[0] = 100; // we changed the array of twin's 0th index value here
        System.out.println(Arrays.toString(twin.arr));
        System.out.println(Arrays.toString(kalai.arr)); // kalai's arr is also changed this is known as shallow copying
        // coz in shallow copy the primitives copy are created newly but objects copy are pointing or referring to
        // the original object's value not creating newly
        // solution is deep copy where for objects also new copy is created so kalai.arr values will not change
        // by changing the twin.arr values
    }
}
