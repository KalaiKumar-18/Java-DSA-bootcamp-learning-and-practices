package kalai.kumar.Recursions;

// RECURSION means the function that calls itself

public class NumExRecursionIntro {
    public static void main(String[] args) {
        print(1);
    }
    static void print(int n){
        if(n==5) {
            System.out.println(5);
            return;
        }
        System.out.println(n);

        //recursive call
        //if you are calling the function again and again, you can treat it as separate call in the stack

        //this is called as tail recursion
        // coz this is the last function call
        print(n + 1);
    }
}
