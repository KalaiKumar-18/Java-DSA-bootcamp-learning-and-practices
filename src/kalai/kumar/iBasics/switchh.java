package kalai.kumar.iBasics;

import java.util.Scanner;

public class switchh {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
//        String fruit = in.next();
//            if (fruit.equals("Apple")) {
//                System.out.println("a sweet red fruit");
//            }
//            if (fruit.equals("Mango")) {
//                System.out.println("King of fruits");
//            }
//            if (fruit.equals("Orange")) {
//                System.out.println("a round fruit");
//            }
//            if (fruit.equals("Grapes")) {
//                System.out.println("Small fruit");
//            }
//            else{
//                System.out.println("Enter valid fruit name");
//            }


//        switch (fruit) {
//            case "Apple":
//                System.out.println("Sweet red fruit");
//                break;
//            case "Mango":
//                System.out.println("King of fruits");
//                break;
//            case "Orange":
//                System.out.println("A round fruit");
//                break;
//            case "Grapes":
//                System.out.println("Small fruit");
//                break;
//            default:
//                System.out.println("Enter valid fruit name");
//        }


//        if (fruit.equals("Apple")) {
//            System.out.println("Sweet red fruit");
//        } else if (fruit.equals("Mango")) {
//            System.out.println("King of fruits");
//        } else if (fruit.equals("Orange")) {
//            System.out.println("A round fruit");
//        } else if (fruit.equals("Grapes")) {
//            System.out.println("Small fruit");
//        } else {
//            System.out.println("Enter valid fruit name");
//        }


//        switch (fruit) {
//            case "Apple" -> System.out.println("Sweet red fruit");
//            case "Mango" -> System.out.println("King of fruits");
//            case "Orange" -> System.out.println("A round fruit");
//            case "Grapes" -> System.out.println("Small fruit");
//            default -> System.out.println("Enter valid fruit name");
//        }


          int day = in.nextInt();
//        if (day == 1) {
//            System.out.println("Monday");
//        } else if (day == 2) {
//            System.out.println("Tuesday");
//        } else if (day == 3) {
//            System.out.println("Wednesday");
//        } else if (day == 4) {
//            System.out.println("Thursday");
//        } else if (day == 5) {
//            System.out.println("Friday");
//        } else if (day == 6) {
//            System.out.println("Saturday");
//        } else if (day == 7) {
//            System.out.println("Sunday");
//        }

//        switch(day){
//            case 1 -> System.out.println("Monday");
//            case 2 -> System.out.println("Tuesday");
//            case 3 -> System.out.println("Wednesday");
//            case 4 -> System.out.println("Thursday");
//            case 5 -> System.out.println("Friday");
//            case 6 -> System.out.println("Saturday");
//            case 7 -> System.out.println("Sunday");
//        }

        switch (day) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
                System.out.println("Weekday");
                break;
            case 6:
            case 7:
                System.out.println("Weekend");
                break;
        }

        switch (day) {
            case 1, 2, 3, 4, 5 -> System.out.println("Weekday");
            case 6, 7 -> System.out.println("Weekend");
        }
    }
}
