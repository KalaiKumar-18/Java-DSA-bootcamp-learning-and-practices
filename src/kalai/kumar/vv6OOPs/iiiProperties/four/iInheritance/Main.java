package kalai.kumar.vv6OOPs.iiiProperties.four.iInheritance;

public class Main {
    public static void main(String[] args) {
        box Box = new box();
        box Box1 = new box(4);
        box Box2 = new box(2.3,3.3,4.4);
        box Box3 = new box(Box2);
        boxweight Box4 = new boxweight(1,2,3,4);
        System.out.println(Box.h + " " + Box.w + " " + Box.l);
        System.out.println(Box1.h + " " + Box1.w + " " + Box1.l);
        System.out.println(Box2.h + " " + Box2.w + " " + Box2.l);
        System.out.println(Box3.h + " " + Box3.w + " " + Box3.l);
        System.out.println(Box4.h + " " + Box4.w + " " + Box4.l + " " + Box4.weight);

        box Box5 = new boxweight(1,2,3,4);
        System.out.println(Box5.w);
//        System.out.println(Box5.weight); // gives error // the type of the reference variable that
//        determines what can be accessed not the type of the object i.e. Box5 of ref.var. of box type is
//        referring to the box weight object type, so ref.ver. type determines what can be accessed

        // there are many variables in the child and parent classes
        // you are given access to variables that are in the ref. type i.e. boxweight
        // hence, you would have access to weight variable
        // this also means, that the ones you are trying to access should be initialised
        // but here, the obj itself is of type parent class, how will you call the constructor i.e.
        // the child classed below can know what is above but parent above can't know what is below
        // so parent class doesn't know about the weight variable
        // this is why error
//        boxweight Box6 = new box(1,2,4); // shows error

        boxprice Box6 = new boxprice(1,2,3);

        boxcolor color = new boxcolor("blue");
        boxcolor color2 = new boxcolor(color);
        boxcolor color3 = new boxcolor();
        System.out.println(color.color);
        System.out.println(color2.w);
        System.out.println(color3.weight);



        // if we use final keyword in the parent class box class then we can't inherit any child class, if we try to do
        // it then it will show error
        // if the class is final then implicitly it's methods will also be final


        box obj = new boxweight();
        obj.greeting();
        boxweight obj1 = new boxweight();
        obj1.greeting();
        // if greeting method in boxweight is commented still we can use the greeting method in the box class
        // using boxweight reference type with boxweight object
        // Overriding depends on objects
        // static stuffs doesn't depend on the object
        // hence, we can't be override static methods
        boxweight.greeting(); // you can inherit but you can't override



        box a = new box(1,2,3,4);
        boxweight b = new boxweight();
        box c = new boxweight(1,2,3,4);

        System.out.println(a.weight);
        System.out.println(b.weight);
        System.out.println(c.weight); // here weight is called from the parent class default value though
        // the weight instance variable is present in both the parent and child class overriding does not
        // apply in instance variables so reference type determined the call during compile time rather by
        // the object type during the run time


        // polymorphism does not apply to instance variables like double weight in box class parent class
        // both overloading and overriding does not apply to instance variables
    }
}
