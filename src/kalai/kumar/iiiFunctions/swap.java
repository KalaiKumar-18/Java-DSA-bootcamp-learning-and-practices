package kalai.kumar.iiiFunctions;

public class swap {
    public static void main(String[] args) {
//        int a = 10;
//        int b = 20;
//        // code for swapping numbers
//        int temp = a;
//        a = b;
//        b = temp;
//
//        System.out.println(a+" "+b);

//        int a = 10;
//        int b = 20;
//        swap(a,b);
//        System.out.println(a+" "+b);
// here swapping is not work bcoz in java there is only pass by value not pass by reference so the value
// will be passed from the main function to the swap function but not the reference


        String name = "Kalai kumar";
        swapname(name);
        System.out.println(name);
// here name variable is pointing to object kalai also the naam variable bcoz of pass by value and not
// pass by reference and this naam is the copy of the name variable thats how pass by value works
// and here we are not changing the valuie rather we are creating a new value i.e naam = virat
    }

    static void swapname(String naam) {
        naam = "Virt Kohli";
    }

    static void swap(int a, int b){
        int temp = a;
        a = b;
        b = temp;
        return;
    }
}
// in primitives data types like int char byte etc... we are just passing the values but in rest others like objects and reference
// and complex data types we are passing the value of the reference so here the original value will be changed
// we cannot modify the string due to some security reasons but we can modify the arrays in next ex changevalue...


//