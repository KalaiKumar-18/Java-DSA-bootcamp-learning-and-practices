package kalai.kumar.vv6OOPs.viInterfaces.ExtendDemo2;

public interface A {

    // static interface methods should always have a body
    // coz it can't be inherited, coz it can't be overridden, coz it is not depend on the objects
    // so it can be used in the interface only
    // we should call it via the interface name in the main class after the object creation
//    static void hello();
    static void hello(){
        System.out.println(" hi static method ");
    }


    default void fun() {
        System.out.println(" Hi I'm in A");
    }
    // here though the method is an abstract, but it's not overridden in the main class and doesn't show error
    // coz of default keyword
}
