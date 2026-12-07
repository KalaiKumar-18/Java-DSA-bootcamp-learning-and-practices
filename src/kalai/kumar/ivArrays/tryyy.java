package kalai.kumar.ivArrays;

import java.util.*;

public class tryyy {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print(" Enter the row size = ");
        int row = in.nextInt();
        System.out.print(" Enter the col size = ");
        int col = in.nextInt();

        System.out.print(" Enter the values of the array = ");
        int[][] a = new int[row][col];
        for (int i = 0; i < row; i++) {
            for (int j = 0; j < col; j++) {
                a[i][j] = in.nextInt();
            }
        }
        for(int[] aa : a){
            System.out.println(Arrays.toString(aa));
        }
        System.out.println();

        System.out.print(" Enter the row size = ");
        int row1 = in.nextInt();
        System.out.print(" Enter the col size = ");
        int col1 = in.nextInt();

        System.out.print(" Enter the values of the array = ");
        int[][] b = new int[row1][col1];
        for (int i = 0; i < row; i++) {
            for (int j = 0; j < col; j++) {
                b[i][j] = in.nextInt();
            }
        }
        for(int[] bb : b){
            System.out.println(Arrays.toString(bb));
        }
        System.out.println();

        for (int i = 0; i < row; i++) {
            int n = 2;
            for (int j = 0; j < col; j++) {
                a[2-n][2-j] = a[i][j];
                n--;
            }
        }

        for(int[] aa1 : a){
            System.out.println(Arrays.toString(aa1));
        }
        System.out.println();
    }
}
