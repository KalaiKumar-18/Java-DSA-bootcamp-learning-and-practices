package kalai.kumar.vv6OOPs.iiiProperties.four.iInheritance;

public class box {
    double h;
    double w;
    double l;
    double weight;

    box(double weight,double a, double b, double c){
        this.weight = -11;
        this.h = -11;
        this.w = -11;
        this.l = -11;
    }
    box () {
        this.weight = -11;
        this.h = -1;
        this.w = -1;
        this.l = -1;
    }


    static void greeting(){
        System.out.println("I am in the box class, hi!!! ");
    }


    // cube
    box (double side){
        this.h = side;
        this.w = side;
        this.l = side;
    }

    box (double a, double b, double c){
        this.h = a;
        this.w = b;
        this.l = c;
    }

    box (box old) {
        this.h = old.h;
        this.w = old.w;
        this.l = old.l;
    }

    public void information(){
        System.out.println(" running the box ");
    }
}
