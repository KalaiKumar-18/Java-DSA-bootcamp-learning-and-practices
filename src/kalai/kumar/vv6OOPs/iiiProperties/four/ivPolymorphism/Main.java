package kalai.kumar.vv6OOPs.iiiProperties.four.ivPolymorphism;

public class Main {
    public static void main(String[] args) {
        circle c = new circle();
        shapes s = new shapes();
        square sq = new square();
        triangle t = new triangle();

        shapes cc = new circle();

        c.area();
        cc.area(); // prints circle but as per rules it should be shapes coz reference type should have determined
        // coz here the method in child class circle is overriding the method area in the parent class
        // so what it is able to access is defined by the reference type but which one it can access is defined
        // by the object type which is known as UPCASTING and this whole process shows how OVERRIDING works
        s.area();
    }
    // here we used one type of polymorphism where the definition is same but the body is different
    // but in the inheritance box() box(box old) , we used another type of polymorphism
    // where the definition is different but the body is same
}
