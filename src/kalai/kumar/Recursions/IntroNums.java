package kalai.kumar.Recursions;

//here the functions all has the same body prints and calls next function except the last one

public class IntroNums {
    public static void main(String[] args) {
        // write a function that takes in a number and print it
        // print first 5 numbers: 1,2,3,4,5.
        print(1);
    }
    static void print(int n){
        System.out.println(n);
        print1(2);
    }
    static void print1(int n){
        System.out.println(n);
        print2(3);
    }
    static void print2(int n){
        System.out.println(n);
        print3(4);
    }
    static void print3(int n){
        System.out.println(n);
        print4(5);
    }
    // here the body changed, it only prints but don't call's any function
    static void print4(int n){
        System.out.println(n);
    }
}
