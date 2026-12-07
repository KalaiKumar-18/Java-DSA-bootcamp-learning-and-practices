package kalai.kumar.iiiFunctions;

import java.util.Arrays;

public class VariableArguments { // we use var args when we dont know the amount of inputs we give
    // length is not constant
    public static void main(String[] args) {
        fun(1,2,3,4,5,66,77,567,4546,345345);
        multiple(111,222,"apple","kalai","virat");
    }
    static void fun(int ...v){ // int/char/string ...v is equal to array
        System.out.println(Arrays.toString(v));
    }

    static void multiple(int a, int b, String ...v){ // varargs should always come at last
        System.out.println(Arrays.toString(v));
    }
}
