package kalai.kumar.vv6OOPs.iStaticExHumanClass;

public class Human {
        int age;
        String name;
        int salary;
        boolean married;

        static long population; // the variables which is independent of objects they are called as
    // static variables

        static void message(){
            System.out.println(" Hello World ");
//            System.out.println(this.age); // gives error coz this is a static method which is independent of objects
            // so we cant use something which is dependent on object
        }
        public Human(int age, String name, int salary, boolean married) {
            this.age = age;
            this.name = name;
            this.salary = salary;
            this.married = married;

            Human.population += 1; // they are static i.e. fact so they  are called by using the .this or object
            // rather by the class name itself
            // if it's called by this.population += 1; also gives the same output of 2,
            // but it is a convention to put the class name not this

            Human.message(); // also this.message(); works
        }
    }
