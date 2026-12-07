package kalai.kumar.vv6OOPs.iiSingleTon;
import kalai.kumar.vv6OOPs.ivAccessControls.A;
public class Main {
    public static void main(String[] args) {
        singleton obj = singleton.getinstance();

        singleton obj1 = singleton.getinstance();

        singleton obj2 = singleton.getinstance();

        // all 3 reference variable is pointing to just one object


        A a = new A(10, 10, 10,"kalai");
        int n = a.getNum();  // though it's a different package different class we can access private data member via a
        // public constructor within that class
        String s = a.name; // it's public so we can access from anywhere(different package and class)
        //int number = a.num1; // cant be accessed coz it's not public/private/protected, just an instance
        // variable(default access modifier) can be accessed anywhere with the package but not elsewhere
//        int number = a.num2; //can't be accessed coz it is protected
    }
}
