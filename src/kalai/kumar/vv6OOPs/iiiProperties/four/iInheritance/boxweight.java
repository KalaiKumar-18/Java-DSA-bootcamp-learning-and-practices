package kalai.kumar.vv6OOPs.iiiProperties.four.iInheritance;

public class boxweight extends box {
    double weight;

    boxweight(){
        this.weight = -1;
    }

//    @Override
//    static void greeting(){
//        System.out.println("I am in the boxweight class, Hiii!!! ");
//    }


    boxweight(double side, double weight){
        super(side);
        this.weight = weight;
    }

//    boxweight(boxweight old){
//        super(old);
//        this.weight = weight;
//    }  // shows error coz other old or anything they just variable names that we give for a copy constructor.
    // copy constructor can't be more than one so why it shows error

    boxweight(boxweight other){
        super(other);
        weight = other.weight;
        // here the super gives no error coz it is same like the box Box6 = new boxweight(1,2,3,4);
        // here the boxweight other is box old in parent class box(box old) so the reference type is box old
        // and the object type is boxweight type i.e. boxweight other
        // hence, has access to h,l,w but not the weight
        // so by using super we can invoke the box type though super has boxweight type object
    }

    public boxweight(double a, double b, double c, double weight) {
        super(a, b, c); // what is this? it says call the parent class constructor
        // used to initialize values present in the parent class i.e. box(a,b,c){}
        // here if the double is private in the parent class then here it won't show an error coz it is calling
        // the parent class itself not accessing the value of the parent class
        // private - can only be accessed in that file itself only

        // super(); refers to the class above this class i.e. parent class
        // super(); in the parent class is correct, it refers to the object class in java i.e. each
        // every class we create is inherited from this object class of java

        // difference bet super. and this. i.e. if parent class also contains weight variable
        // then if we need to access the weight of parent class we need to ues super.weight, for child class
        // weight we use this.weight
        System.out.println(this.weight);
        System.out.println(super.w);
        System.out.println(this.w);

        this.weight = weight;
        // if the super() is used after this.weight=weight then it will show error coz child class cares
        // about the parent class but not vice versa so super should be initialised first els it would show error
        // parent class has no knowledge about the child class, and it doesn't care about it

        // if we don't use super() here then the default parent class constructor i.e. box () {}
    }


}
