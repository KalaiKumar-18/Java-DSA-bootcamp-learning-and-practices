package kalai.kumar.vv6OOPs.iStaticExHumanClass;

public class Main {
    public static void main(String[] args) {
        Human one = new Human(24, " kalai ", 15000, false);
        Human two = new Human(34, " kumar ", 30000, true);
        System.out.println(one.name);
        System.out.println(Human.population);
        System.out.println(Human.population); // we can one.pop ,but it is best and convention to use class name

        // 1. without the object being created or referenced the static variable can be accessed and modified
        // 2. we can create static methods as well ex: public static void main
                // if you want to run anything inside a class, you have to create object of that class. but
                // 1st main function will run but how without creating an object? - hence we should be able to run
                // main without creating any object of the class in which the main is, i.e. psvm should run
                // without creating an object of class Main, that's why psvm is static
        // whatever static is belongs to the class and not to the object
        // 3. static method can access only the static data can't access non-static data
                /*
                  ex: public class main{
                    psvm(){
                      greeting(); // cant access greeting which is non-static
                    }
                    // we know that something which is not static, belongs to an object
                    void greeting(){
                     sout("hello");
                    }
                  }
                 */

        Main funn = new Main();
        funn.fun2(); // now object is created for fun2 and the greeting() inside that also become part of this
    }
    // this is not dependent on objects
    static void fun(){
//        greeting(); // gives error - static method cant access non - static data
        //we cant use this coz it requires an instance, but the function we are using it does not depend on instances

        // you cannot access non-static stuff without referencing their instances in a static context
        // hence, here we are referencing it
        Main obj = new Main();
        obj.greeting();
    }

    void fun2(){
        greeting();
    }

    void greeting(){
//        fun(); // we can call static method in a non-static function
        System.out.println(" Hello World ");
    }
}
