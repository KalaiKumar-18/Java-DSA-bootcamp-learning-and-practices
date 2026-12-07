package kalai.kumar.vv6OOPs;

import java.util.ArrayList;
import java.util.Arrays;

public class introo {
    public static void main(String[] args) {
        //store 5 roll numbers
        int[] num = new int[5];

        //store 5 names
        String[] names = new String[5];

        // data of 5 students : {roll.no., name, mark}
        int[] rno = new int[5];
        String[] name = new String[5];
        float[] mark = new float[5];

        student[] students = new student[5];
//        student kalai; // here kalai is not initialised its just declared
//        //System.out.println(Arrays.toString(students)); // gives null value array
//        kalai = new student(); // now it gets initialised
//        // in one line initialisation is
        student kalai = new student();
//        System.out.println(kalai); // gives java's random value as the output
//        System.out.println(kalai.rno); // gives its default value 0
//        System.out.println(kalai.mark); // gives its default value 0.0
//        System.out.println(kalai.name); // gives its default value null

//        kalai.rno = 14;
//        kalai.name = "kalai";
//        //kalai.mark = 93.4f;
//        System.out.println(kalai.rno); // 14
//        System.out.println(kalai.name); // kalai
//        System.out.println(kalai.mark); // 93.4 // 90.0

        // adding all the properties in one line using constructor i.e. student();
//        kalai.greeting(); // my name is kalai
//        kalai.changename("kumar");
//        kalai.greeting(); // my name is kumar

        student dhana = new student(10, "dhana", 99.9f);
        System.out.println(dhana.rno);
        System.out.println(dhana.name);
        System.out.println(dhana.mark);

        student random = new student(kalai);
        System.out.println(random.name);

        student random2 = new student();

        // how memory storage is if two variables pointing to the same object
        student one = new student();
        student two = one;
        one.name = "something";
        System.out.println(two.name); // something // values changed like in the arrays
    }
    // create a class
    // for every single student
    static  class student {
        int rno;
        String name;
        float mark = 90.0f;

        // adding all the properties in one line using this constructor
        // this runs when we create a new object

        // we need a way to add the values of the above properties object by object
        // so we need one wor to access every object i.e. this. which will replace this with the object created
        student (){
//            this.rno = 14;
//            this.name = "kalai";
//            this.mark = 93.4f;
            this(19, "dhines", 100.0f);
            // this is how you call a constructor from another constructor
            // internally: new student(19, "dhines", 100.0f);
        }

        void greeting() {
//            System.out.println("my name is " + name);
            System.out.println("my name is " + this.name); // both print same name
        }

        void changename(String newname){
            name = newname;
        }

        // student virat = new student(18, "virat kohli", 100.0f);
        // here, .this will be replaced by virat
        // this is the streamlined and correct way of initialising the object
        student (int rno, String name, float mark){
//            rno = rno; // 0
//            name = name; // null
//            mark = mark; // 90.0

//            rno = roll; // 10
//            name = naam; // dhana
//            mark = marks; // 99.9

//            this.rno = roll; // 10
//            this.name = naam; // dhana
//            this.mark = marks; // 99.9

            this.rno = rno; // 10
            this.name = name; // dhana
            this.mark = mark; // 99.9
        }
        // this two constructors with and without arguments is called polymorphism
        // and accessing this with creating an obj like student kunar = new student(); and
        // student kunar = new student(14, "kalai", 90.0f); this is called function overloading

        student (student other){
            this.rno = other.rno; // this is random and other is kalai
            this.name = other.name;
            this.mark = other.mark;
        }
        // simply .this is what object we are referring to
    }
}
