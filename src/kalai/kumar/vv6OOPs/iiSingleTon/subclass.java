package kalai.kumar.vv6OOPs.iiSingleTon;

import kalai.kumar.vv6OOPs.ivAccessControls.A;
import org.w3c.dom.ls.LSOutput;

// accessing protected data in the subclass of the same package
public class subclass extends A {
    public subclass(int num, int num1, int num2, String name) {
        super(num, num1, num2, name);
    }


    // we can access the protected data but only through the subclass reference, not through a parent class object
    // so why obj.num2 doesn't work but works when we call just the num2 or this.num2 without having static in the psvm
//    public void main(String[] args) {
//        System.out.println(num2);
//    }

    // here why A a = new A(); doesn't work but sc a = new sc(); works coz, we are in another package and sc
    // extends A, A doesn't know about the child sc but sc knows about A i.e. below one knows what is
    // above but above one doesn't know what is below
    // so why in another package subclass of the parent class can access the protected data only via subclass
    // reference not by the object of the parent class
    public static void main(String[] args) {
        A obj = new A(10,10,10,"kalai");
        //System.out.println(obj.num2);

        subclass obj1 = new subclass(10,10,10,"kumar");
        System.out.println(obj1.num2);
    }

}
