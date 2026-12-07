package kalai.kumar.vv6OOPs.iiiProperties.four.iInheritance;

// example of multilevel inheritance box -> boxweight -> boxprice
public class boxprice extends boxweight {

    double cost;

    boxprice(){
        super();
        this.cost = -1;
    }

    boxprice(boxprice other){
        super(other);
        this.cost = other.cost;
    }

    public boxprice(double cost) {
        this.cost = cost;
    }

    boxprice(double l, double w, double h, double weight, double cost){
        super(l,w,h,weight);
        this.cost = cost;
    }

    boxprice(double side, double weight, double cost){
        super(side,weight);
        this.cost = cost;
    }
}
