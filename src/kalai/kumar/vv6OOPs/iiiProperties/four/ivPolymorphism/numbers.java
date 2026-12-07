package kalai.kumar.vv6OOPs.iiiProperties.four.ivPolymorphism;

public class numbers {

    double sum (double a, int b){
        return a+b;
    }

    double sum(int a, int b) {
        return a+b;
    }

    int sum(int a,int b,int c){
        return a+b+c;
    }

    public static void main(String[] args) {
         numbers obj = new numbers();

         obj.sum(1,2);
         obj.sum(1,2,3);
         obj.sum(1.1,1); // here the int sum automatically converts double to int
        // obj.sum(1,1.1); // gives error coz type casting rule int can't be converted to double

        // here the obj.sum determines which constructor or method should be called during the compile time
        // that's why it's a compile time polymorphism
        // but the memory allocation happens on run time
    }
}
