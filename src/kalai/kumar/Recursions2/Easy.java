package kalai.kumar.Recursions2;

import org.w3c.dom.ls.LSOutput;

public class Easy {
    public static void main(String[] args) {
//        fun(5);
//        funrev(5);
//        funboth(5);
        concept(5);
    }

    static void concept(int n){
        if(n==0){
            return;
        }
        System.out.println(n);
        //concept(n--); // gives error coz 5 is only printed and goes on infinite times coz n-- means run the
                      // function n then subtract it.
        concept(--n); // here first subtract then run the function
        // but both n-- and --n are same i.e. n=n-1 -> the only difference is when it is subtracted
    }

    static void fun(int n){
        if(n==0){
            return;
        }
        System.out.print(n+" ");
        fun(n-1);
    }

    static void funrev(int n){
        if(n==0){
            return;
        }
        funrev(n-1);
        System.out.print(n+" ");
    }

    static void funboth(int n){
        if(n==0){
            return;
        }
        System.out.print(n+" "); // first printed value and calling the next value function
        funboth(n-1);
        System.out.print(n+" "); // first all the functions are called then printing the values from the last after
        // ending the function in the call stack its value is printed then comes to the previous value function
        // and does the same, so values are printed in reverse
    }
}

// Time complexity and space complexity in all functions are same i.e. 0(n)