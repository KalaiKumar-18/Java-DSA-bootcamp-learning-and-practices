package kalai.kumar.vv6OOPs.iiiProperties.four.iInheritance;

// example of hierarchical inheritance boxweight has two child classes boxprice and boxcolor
public class boxcolor extends boxweight {
    String color;

    boxcolor(){
        this.color = "red";
    }

    boxcolor(String color){
        this.color = color;
    }

    boxcolor(boxcolor other){
        super(other);
        this.color = other.color;
    }

    public boxcolor(double a, double b, double c, double weight, String color) {
        super(a, b, c, weight);
        this.color = color;
    }
}
