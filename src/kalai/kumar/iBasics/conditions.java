package kalai.kumar.iBasics;

import java.util.Scanner;

public class conditions {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int salary = in.nextInt();
        if (salary > 30000){
            salary += 2000;  // salary = salary + 2000
        }else if(salary < 10000){
            salary += 1000;
        }else{
            salary += 500;
        }
        System.out.println(salary);
    }
}
