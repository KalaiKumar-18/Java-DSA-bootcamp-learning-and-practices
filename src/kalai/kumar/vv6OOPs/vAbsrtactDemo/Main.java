package kalai.kumar.vv6OOPs.vAbsrtactDemo;

public class Main {
    public static void main(String[] args) {
        Son son = new Son(24);
        son.career();
        Daughter daughter = new Daughter(21);
        daughter.career();
        // these are the simple overriding stuff i.e. run time dynamic polymorphism only difference the parent
        // class has abstract method instead of a simple method

        // calling the constructor of an abstract class
        // we can't without the overriding stuffs within it
//        parent dad = new parent(50);
//        parent mom = new parent(45) {
//            @Override
//            void career() {
//
//            }
//
//            @Override
//            void partner() {
//
//            }
//        };

        parent.hello(); // calling a static method of an abstract class name i.e. parent

        son.greeting();


        // though we can't create an object of the abstract class, but we can use the abstract class as
        // the reference variable for the object of the child class like below
        // it is polymorphism since overriding is occurred so which method should the SecDaughter access
        // depends on the object type, so method in the child will only run, so no error
        parent SecDaughter = new Daughter(26);
        SecDaughter.career();

        System.out.println(son.value);

        System.out.println(son.age);

        System.out.println(son.n);


        // parent son2 = new Son(33);
        //int n = son2.n; // here gives error, son2 can't access the variable n, coz it's not overridden or
        // polymorphism so which one should access depends on the reference type i.e. parent which doesn't know
        // about the variable n in the child class
    }
}
