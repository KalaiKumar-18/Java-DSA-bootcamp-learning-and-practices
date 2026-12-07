package kalai.kumar.vv6OOPs.ivAccessControls;

import org.w3c.dom.ls.LSOutput;

// accessing protected data in the subclass of the same package
public class subclass extends A{
    public subclass(int num, int num1, int num2, String name) {
        super(num, num1, num2, name);
    }

    public static void main(String[] args) {
        A obj = new A(10,10,10,"kalai");
        System.out.println(obj.num2);

        subclass obj1 = new subclass(10,10,10,"kumar");
        System.out.println(obj1.num2);


        System.out.println(obj1 instanceof Object); // to check whether obj/obj1 or anything is an instance
        // of A/subclass/Object by using this instanceof
    }
}
