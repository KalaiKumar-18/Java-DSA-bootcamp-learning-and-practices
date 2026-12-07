package kalai.kumar.iiiFunctions;

import java.util.Arrays;

public class ChangeValue {
    public static void main(String[] args) {
        int[] arr = {1,2,3,4,5};
        change(arr);
        System.out.println(Arrays.toString(arr));
// here in arrays we are modifying the arrays by passing the value of the reference
// so the original value will be changed unlike in strings
    }
    static void change(int[] num){
        num[0]=99;// if you make change to the object via this ref variable, the same object will be changed
    }
}
// in java we dont have pointers and we cant get address so there is only call by value


// in this code there is scoping example i.e the num var in void function can only be called in that
// function itself and the same applies for the main function variables, this also the same for parameters or
// arguments