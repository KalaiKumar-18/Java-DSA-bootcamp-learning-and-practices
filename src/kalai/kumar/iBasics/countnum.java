package kalai.kumar.iBasics;

public class countnum {
    public static void main(String[] args) {
        int num = 12356;
        int count = 0;
        while(num >0){
            int rem = num % 10;
            if(rem == 4){
                count += 1;
            }
            num /= 10; // num = num / 10
        }
        System.out.println(count);
    }
}
