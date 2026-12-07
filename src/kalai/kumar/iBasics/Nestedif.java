package kalai.kumar.iBasics;

import java.util.Scanner;

public class Nestedif {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int empID = in.nextInt();
        String department = in.next();
        switch(empID){
            case 1:
                System.out.println("Kalai kumar");
                break;
            case 2:
                System.out.println(" Virat Kohli");
                break;
            case 3:
                System.out.println("Employee number 3");
                switch(department){
                    case "IT":
                        System.out.println("IT department");
                        break;
                    case "Software":
                        System.out.println("Software department");
                }
                break;
            default:
                System.out.println("Enter crct empID");
        }

// better way to write
        switch (empID) {
            case 1 -> System.out.println("Kalai kumar");
            case 2 -> System.out.println(" Virat Kohli");
            case 3 -> {
                System.out.println("Employee number 3");
                switch (department) {
                    case "IT" -> System.out.println("IT department");//we can also add another switch case here
                    // and goes on
                    case "Software" -> System.out.println("Software department");
                }
            }
            default -> System.out.println("Enter crct empID");
        }
    }
}
