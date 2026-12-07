package kalai.kumar.Recursions4;

import java.util.Arrays;

public class Q1Patterns {
    public static void main(String[] args) {
//        triangle(4,0);
//        triangle2(4,0);
        int[] arr = {4,3,2,1};
//        bubble(arr,arr.length-1,0);
//        System.out.println(Arrays.toString(arr));
        selection(arr,arr.length,0,0);
        System.out.println(Arrays.toString(arr));
    }

    // my try
    static void pattern1(int row, int col){
        for (int i = col; i < row; i++) {
            System.out.print("* ");
        }
        System.out.println();
        if(row==1) return;
        pattern1(row-1,col);
    }

    // kunal answer
    static void triangle(int row, int col){
        if(row == 0) return;
        if(row > col){
            System.out.print("* ");
            triangle(row, col+1);
        }else{
            System.out.println();
            triangle(row-1,0);
        }
    }

    // just changing the lines of call functions and the printing *
    // print starts after completion of calling functions and while returning
    static void triangle2(int row, int col){
        if(row == 0) return;
        if(row > col){
            triangle2(row, col+1);
            System.out.print("* ");
        }else{
            triangle2(row-1, 0);
            System.out.println();
        }
    }


    // bubble sort using recursion
    static void bubble(int[] arr, int row, int col){
        if(row == 0) return;
        if(row > col){
            if(arr[col] > arr[col+1]){
                int temp = arr[col];
                arr[col] = arr[col+1];
                arr[col+1] = temp;
            }
            bubble(arr,row,col+1);
        }else{
            bubble(arr,row-1,0);
        }
    }


    static void selection(int[] arr, int row, int col, int max){
        if(row == 0) return;
        if(row > col){
            if(arr[col] > arr[max]){
                selection(arr,row,col+1,col);
            }else{
                selection(arr,row,col+1,max);
            }
        }else{
            int temp = arr[max];
            arr[max] = arr[row-1];
            arr[row - 1] = temp;
            selection(arr,row-1,0,0);
        }
    }
}
