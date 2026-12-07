package kalai.kumar.iBasics;

import java.util.Scanner;

public class typecasting {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // type casting
//        int num = (int)(56.44);
//        System.out.println(num);

        // type conversion in expressions
//        int aa = 257;
//        byte bb = (byte)(aa);
//        System.out.println(bb);

//        byte a = 20;
//        byte b = 30;
//        byte c = 100;
//        int d = a * b / c;
//        System.out.println(d);

//        int n = 44;
//        byte m = n * 2;
//        System.out.println(m);

//        int n = 'A';
//        System.out.println(n);

//        System.out.println(3 * 34.73479876f);

        byte b = 23;
        char c = 'A';
        int i = 5000;
        float f = 23.223f;
        double d = 0.235735;
        short s = 123;
        double result = (s * b) + (i / c) + (d * s);
        System.out.println((s * b) +" "+ (i / c) +" "+ (d * s));
        // float + int + double = double
        System.out.println(result);
    }
}
