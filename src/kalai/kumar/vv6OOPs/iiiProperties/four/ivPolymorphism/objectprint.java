package kalai.kumar.vv6OOPs.iiiProperties.four.ivPolymorphism;

public class objectprint {

    int num ;

     objectprint(int num) {
        this.num = num;
    }

    @Override
    public String toString() {
        return "objectprint{" +
                "num=" + num +
                '}';
    }

    public static void main(String[] args) {
        objectprint obj = new objectprint(22);
        System.out.println(obj); // here obj instead of obj.num so it gives random output with class
        // name object method name print and @ plus hashcode and the obj that we have called doesn't have
        // toString method so why it calls default one i.e. toString method in the object class println method
        // and calls obj.toString
        // coz every class extends/ inherits the object class of java

        // after we have our own toString method then it overrides the toString method in the parent class i.e.
        // object class of java and during runtime with dynamic method dispatch the object type deciding
        // which toString method should run


        // if we use final keyword in any method that can't be overridden, this is for performance enhancement coz
        // the compiler during compiling no need to resolve anything with the help of dynamic method dispatch mechanism
        // since there is no override so it can actually call the reference type directly and no need for extra steps
        // this is also known as EARLY BINDING coz it resolved during the compile time but if final is not there then
        // it is resolved during the run time due to overriding and this is known as LATE BINDING


    }
}
