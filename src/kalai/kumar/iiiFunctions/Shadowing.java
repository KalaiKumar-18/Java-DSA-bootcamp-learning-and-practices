package kalai.kumar.iiiFunctions;

public class Shadowing {
    static int x = 100;// this will be shadowed at line 8
    public static void main(String[] args) {
        System.out.println(x);//100
        int x = 50;// the class variable at line 4 is shadowed by this
        // int x; //variable is declared here
        // System.out.println(x); // error bcoz x is not initialised yet, scope begins when the value is initialised
        // x = 50; // value is initialised here
        System.out.println(x);//50
        fun();
    }
    static void fun() {
        System.out.println(x);//100
    }
}
