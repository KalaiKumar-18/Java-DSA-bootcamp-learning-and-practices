package kalai.kumar.vv6OOPs.viInterfaces.ExtendDemo2;

public interface B {
    void greet();

//    default void fun() {
//        System.out.println(" Hi I'm in A");
//    }
    // we tried to put the same default method here which is same like the inheritance problem for which we use
    // interface
    // it's an additional feature of the interface by which the  interfaces could be extended without breaking
    // the existing code
    // this default method is not recommended to use if we have multiple names, if we don't we can use it


    // In the parent class if the method was protected then the overridden method should be better
    // like public but not restrictive like private ( it is in general for all the methods )
    // void greet(); and @override void greet(); is also not allowed but @override public void greet(); is allowed
    // coz default modifier is also less restrictive not allowed
}
