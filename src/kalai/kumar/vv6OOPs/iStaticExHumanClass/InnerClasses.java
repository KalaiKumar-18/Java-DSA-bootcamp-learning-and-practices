package kalai.kumar.vv6OOPs.iStaticExHumanClass;

// outside classes cannot be static.
//  static public InnerClasses {} // gives error
class test {
    static String name;

    public test(String name) {
        test.name = name;
    }
}
public class InnerClasses {
    static class test1 { // here the class test1 is not dependent on the instances or object of the
        // class InnerClasses but can have its own relation with the objects int the psvm so why the
        // output is not same for both the objects
        String name;

        public test1(String name) {
            this.name = name;
        }

        @Override
        public String toString() {
            return name;
        }
    }
    public static void main(String[] args) {
        test one = new test("kalai");
        test two = new test("kumar");
        // here the test class is outside the class InnerClasses hence independent of other class so no error
        System.out.println(one.name);
        System.out.println(two.name);// both prints kumar

        test1 a = new test1("dhana");
        test1 b = new test1("prabu");// shows error coz the class test1 is dependent on other class but
        // doesn't have an object by itself it requires an instance/object of the InnerClasses , but if the class
        // test1 is in the outer class i.e. above the class
        // InnerClasses then there will be no error coz there the class test is independent of other class
        // so solution is by changing the test1 class static
        System.out.println(a.name); // dhana
        System.out.println(b.name); // prabu

        System.out.println(a); // gives random value coz the println method has valueOf which calls .toString but
        // here a and the class test1 doesn't contain arrays so the toString outputs its own value i.e.
        // class names + @ + hash value(a random number)
        // after the override the output won't be random value rather it will output the name dhana
    }
    // static stuffs are resolved during the compile time since it's not dependent on the objects
}
