package kalai.kumar.vv6OOPs.viiGenerics.LambdaFunctions;

import java.util.ArrayList;
import java.util.function.Consumer;

public class A {
    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();
        for (int i = 0; i < 5; i++) {
            list.add(i+1);
        }
        list.forEach((item) -> System.out.println(item*2));
        // item is an every element in the arraylist
        // -> before this are parameters and after that are body of the functions

        // we can store that lambda code in a consumer type as well
        Consumer<Integer> fun = (item) -> System.out.println(item * 2);
        list.forEach(fun);

        Operations sum = (a,b) -> a+b;
        Operations pro = (a,b) -> a*b;
        Operations sub = (a,b) -> a-b;

        A a= new A();
        System.out.println(a.operation(5,4,sum));
        System.out.println(a.operation(5,4,pro));
        System.out.println(a.operation(5,4,sub));
    }

    public int operation(int a, int b, Operations op){
        return op.operate(a,b);
    }
}

interface Operations{
    int operate (int a, int b); // during runtime decides which of the operations it should run
}
