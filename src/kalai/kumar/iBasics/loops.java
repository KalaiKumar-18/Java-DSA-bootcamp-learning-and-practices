package kalai.kumar.iBasics;

public class loops {
    public static void main(String[] args) {
        // for loop syntax
        /*
           for(initialization; condition; increment or decrement){
               //body
           }
//         */
//        Scanner in = new Scanner(System.in);
//        int i = in.nextInt(); // print hello world n times or print 1 to n
//        for (int j = 1; j <= i; j += 1) { // j += 1 or j++
//            System.out.println("hello world!");
//        }

        // while loop syntax
        /*
           initialization;
           while(conditions){
              //body
              increment or decrement;
           }
         */
//        int i = 1;
//        while(i <= 5){
//            System.out.println(i);
//            i++;
//        }

        // do while loop
        /*
          do{
             //body
          }while(conditions);
         */
        int n = 1;
        do{
            System.out.println(n);
            n += 1;
        }while(n<=5);
        // the difference between do while and while is that in do while the loop will come atleast ones
        // even though the conditions are not met
    }
}
