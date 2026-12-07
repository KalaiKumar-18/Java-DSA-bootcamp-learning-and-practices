package kalai.kumar.iiiFunctions;

import java.util.Scanner;

public class functionssum {
    public static void main(String[] args) {
//        Scanner in = new Scanner(System.in);
//        //Q: Take input of two numbers and print the sum
//        System.out.print("Enter the 1st number : ");
//        int num1 = in.nextInt();
//        System.out.print("Enter the 2nd number : ");
//        int num2 = in.nextInt();
//        int sum = num1 + num2;
//        System.out.println("The sum is : " + sum);

        // here we cant do it for 100 or 1000 times so we use methods/ functions
        //syntax for methods
        /*
           access modifiers() return_type name(arguments){
             //body
             return statement;
           }
         */

//        sum();

//        int ans = sum2();
//        System.out.println(ans);

        int ans = sum3(10,20);
        System.out.println(ans);
    }
// return the value questions
    static int sum2(){
        Scanner in = new Scanner(System.in);
        System.out.print("Enter the 1st number : ");
        int num1 = in.nextInt();
        System.out.print("Enter the 2nd number : ");
        int num2 = in.nextInt();
        int sum = num1 + num2;
        return sum;
    }

    // pass the value of numbers when u r calling the method in main()
    static int sum3(int a, int b){
        return a+b;
    }

    static void sum() { // if there is no static it shows error
        Scanner in = new Scanner(System.in);
        System.out.print("Enter the 1st number : ");
        int num1 = in.nextInt();
        System.out.print("Enter the 2nd number : ");
        int num2 = in.nextInt();
        int sum = num1 + num2;
        System.out.println("The sum is : " + sum);
    }
}
