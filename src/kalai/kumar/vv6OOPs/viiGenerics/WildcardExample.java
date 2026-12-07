package kalai.kumar.vv6OOPs.viiGenerics;

import java.util.Arrays;
import java.util.List;

// here T should be either Number or its subclass, it's like even more type checking now
public class WildcardExample<T extends Number>{

    private Object[] data;
    private static int DEFAULT_SIZE = 10;
    private int size = 0; // also working as an index value

    // the code is checked during the compile time but the object is created during the runtime, but during the
    // run time the bytecode doesn't know about what is T, so it can't create the object of this type T
    // so why we can't create a type or an instance of generic type, coz bytecode has no idea during the run time
    public WildcardExample(){
        this.data = new Object[DEFAULT_SIZE];
    }

    public void getList(List<Number> list){
        // wildcard example
        // do something
        // here we can only pass the Number types not its subclasses
        // to also pass its subclasses type then change the parameter of this function
        // to - ( List<? extends Number> list ) , so now we can pass Number Integer Float in this function
    }

    public void add(T num){
        if(isFull()){
            resize();
        }
        data[size++] = num;
    }

    private void resize() {
        Object[] temp = new Object[data.length * 2];
        for (int i = 0; i < data.length; i++) {
            temp[i] = data[i]; // here object is added with another object so need of casting to type T
        }
        data = temp;
    }

    private boolean isFull() {
        return size == data.length;
    }

    public T remove(){
        T removed = (T)data[--size]; // adding bigger in smaller one casting to type T is required
        return removed;
    }

    public T get(int index){
        return (T)data[index];
    }

    public int size(){
        return size;
    }

    public void set(int index, T value){
        data[index] = value; // in bigger one adding smaller one so casting value to T is not required
    }

    @Override
    public String toString() {
        return "CustomArrayList{" +
                "data=" + Arrays.toString(data) +
                ", size=" + size +
                '}';
    }

    public static void main(String[] args) {
//        ArrayList list = new ArrayList(); // gives warning of raw use of parameterized class - solved by generics
//        list.add(12);
//        list.add(14);
//        list.add(16);
//        list.get(0);
//        list.remove(0);
//        list.isEmpty();
//        list.set(0,13);
//        list.size();
//        System.out.println(list);

//        CustomArrayListT list1 = new CustomArrayListT();
//        list1.add(1);
//        list1.add(2);
//        list1.add(3);

//        for (int i = 0; i < 14; i++) {
//            list1.add(2*i);
//        }
//        System.out.println(list1);


//        ArrayList<Integer> list2 = new ArrayList<>();
//        list2.add(111);
        //list2.add("kalai"); // error
        // in our custom arraylist we can only use integers, we can't give string float or other values
        // but in in-built arraylist they have this functionalities like <integer> <string> which is called as
        //  generics, it helps in providing a parameterized type to the class arraylist
        // in these generics we can't add primitive data types, we can only add the classes
        // without that generics i.e. type safety(<>) we can add any type of data, but if we need the user to
        // input the specified datatype then we need type safety functionality


        WildcardExample<Integer> list = new WildcardExample<>();
        list.add(123);
//        list.add("kalai");
        for (int i = 0; i < 13; i++) {
            list.add(2*i);
        }
        System.out.println(list);

        // we extended numbers so we can enter the type either number or its subclass
//        WildcardExample<String> list2 = new WildcardExample<String>(); // error
        WildcardExample<Number> list2 = new WildcardExample<Number>();

    }
}
