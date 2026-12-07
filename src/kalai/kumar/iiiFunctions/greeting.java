package kalai.kumar.iiiFunctions;

import java.util.Scanner;

public class greeting {
    public static void main(String[] args) {
        greeting();
    }
    static void greeting(){
        Scanner in = new Scanner(System.in);
        String greet = in.nextLine();
        System.out.println(greet);
    }
}
