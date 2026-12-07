package kalai.kumar.vv6OOPs.iiiProperties.four.ivPolymorphism;

public class circle extends shapes{
    // this is called connotation - to check whether the method is overriding or not, a simple check
    @Override // it's not showing error means the constructor\method below it is overriding the method in
                // the parent class
    // this will run when the object of the class circle is created
    // hence it is overriding the parent method, this will get prioritised
    void area() {
        System.out.println(" Area is pie * r * r ");
    }
}
