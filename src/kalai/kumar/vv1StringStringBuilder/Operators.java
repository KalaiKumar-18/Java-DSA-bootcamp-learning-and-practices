package kalai.kumar.vv1StringStringBuilder;

import java.util.ArrayList;

public class Operators {
    public static void main(String[] args) {
        System.out.println('a' + 'b');// here the answer is printed by creating new object then after the print and
        // code done the garbage collector will collect it coz it's not stored anywhere,
        // but we can do store them separately
        System.out.println("a" + "b"); // if we use '-' it will show error coz no operator overload in java
        System.out.println('a' + 3);
        System.out.println((char)('a' + 3));
        System.out.println("a" + 3); // here integer will be converted into Integer and that calls toString()
        // this is same as after a few steps: "a" + "1"
        System.out.println("kalai"+new ArrayList<>());
        System.out.println("kalai" + new Integer(56));
        // in these the 2nd part is not a string so it will call toString() then converts into string
        System.out.println(new Integer(56) +""+ new ArrayList<>());
        // '+' operator in java can only be applied for primitives and in all complex objects but at least one
        // of the values should be of type string
        // this is the only operator that is intentionally overloaded in java to support
        // string joining or concatenation
        // but in C++ and python operator overload is there
    }
}
