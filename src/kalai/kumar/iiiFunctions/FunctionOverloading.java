package kalai.kumar.iiiFunctions;

import java.util.Arrays;

public class FunctionOverloading {
    public static void main(String[] args) {
        fun(22);
        fun("kalai");
        fun(222, 333);
     //   demo();  // Ambiguity error when two varargs but no input values
        demo(2,3,4);
        demo("kalai", "kumar");
    }

    static void fun(int a) {
        System.out.println(a);
    }

    static void fun(String name) {
        System.out.println(name);
    }

    static void fun(int a, int b) {
        System.out.println(a + " " + b);
    }
// function overloading performed when there is more than one same set of functions with same name but with
// different arguments or different count of arguments with same type of argument
// during compile time it decides which function to run by the programme


    static void demo(int ...v){
        System.out.println(Arrays.toString(v));
    }
    static void demo(String ...v){
        System.out.println(Arrays.toString(v));
    }
    // function overloading with varargs
}