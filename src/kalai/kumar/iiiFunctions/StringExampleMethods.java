package kalai.kumar.iiiFunctions;

import java.util.Scanner;

public class StringExampleMethods {
    public static void main(String[] args) {
//        String msg = greet();
//        System.out.println(msg);

//
//        String permsg = mygreet("kalai ");
//        System.out.println(permsg);

        Scanner in = new Scanner(System.in);
        System.out.print("Enter u r name ");
        String name = in.nextLine();
        String permsg = mygreet(name);
        System.out.println(permsg);

    }

    static String mygreet(String naam) {
        String msg = "hello " + naam;
        return msg;
    }

    static String greet(){
        String greeting = "Hello World";
        return greeting;
    }
}
