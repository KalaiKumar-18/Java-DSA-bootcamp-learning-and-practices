package kalai.kumar.vv6OOPs.viiGenerics;

import java.util.ArrayList;
import java.util.Arrays;

public class CustomArrayList {

    private int[] data;
    private static int DEFAULT_SIZE = 10;
    private int size = 0; // also working as an index value

    public CustomArrayList(){
        this.data = new int[DEFAULT_SIZE];
    }

    public void add(int num){
        if(isFull()){
            resize();
        }
        data[size++] = num;
    }

    private void resize() {
        int[] temp = new int[data.length * 2];
        for (int i = 0; i < data.length; i++) {
            temp[i] = data[i];
        }
        data = temp;
    }

    private boolean isFull() {
        return size == data.length;
    }

    public int remove(){
        int removed = data[--size];
        return removed;
    }

    public int get(int index){
        return data[index];
    }

    public int size(){
        return size;
    }

    public void set(int index, int value){
        data[index] = value;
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

        CustomArrayList list1 = new CustomArrayList();
//        list1.add(1);
//        list1.add(2);
//        list1.add(3);

        for (int i = 0; i < 14; i++) {
            list1.add(2*i);
        }
        System.out.println(list1);


        ArrayList<Integer> list2 = new ArrayList<>();
        list2.add(111);
        //list2.add("kalai"); // error
        // in our custom arraylist we can only use integers, we can't give string float or other values
        // but in in-built arraylist they have this functionalities like <integer> <string> which is called as generics
        // it helps in providing a parameterized type to the class arraylist
        // in these generics we can't add primitive data types, we can only add the classes
        // without that generics i.e. type safety(<>) we can add any type of data, but if we need the user to
        // input the specified datatype then we need type safety functionality
    }
}
