package kalai.kumar.vv6OOPs.vAbsrtactDemo;

public abstract class parent {
    //can we have variables here? yes we can.
    int age;
    final int value;

    //can we create a constructor of an abstract class? yes we can.
    // can we call this constructor in the Main class? we can't, but can with overrides within it.
    public parent(int age) {
        this.age = age;
        value = 12345;
    }

    // can we create abstract constructors? we can't.
//    abstract parent();

    // we can't create object of an abstract classes, if we create an object of the abstract class like parent mom =
    // new parent(); and if we call mom.career; it won't run coz the career method is empty
    // so why we can't create object of an abstract classes.
    // for the similar reasons why we can't create abstract constructors

    // can we create static abstract methods? - static methods can't be overridden, abstract classes must be overridden
    // so we can't create static abstract classes.
    // but we can create static methods in an abstract class like static void help(){ soUt("hi"); }. and we can
    // call it in the main class through the abstract class name like parent.help();
    static void hello(){
        System.out.println(" static method in an abstract class ");
    }

    // can we have normal method in an abstract class? yes
    void greeting(){
        System.out.println(" normal method in an abstract class ");
    }

    abstract void career();
    abstract void partner();


    // abstract methods should be overridden so if the abstract class is defined final then it can't be
    // overridden by the child class so final can't be defined in an abstract class, if so gives an error
}
