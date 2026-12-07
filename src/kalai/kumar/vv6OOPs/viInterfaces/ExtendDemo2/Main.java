package kalai.kumar.vv6OOPs.viInterfaces.ExtendDemo2;

public class Main implements B,A {

    // though B is only implemented ,but it extends A so both methods in A and B will be overridden here

    @Override
    public void greet() {

    }

    public static void main(String[] args) {
        Main obj = new Main();
        A.hello(); // it can be called only bis the interface name
//        obj.hello(); // it will give error
    }

}
