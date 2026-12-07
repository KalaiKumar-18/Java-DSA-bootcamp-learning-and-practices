package kalai.kumar.vv6OOPs.viInterfaces.NestedInterface;

public class A {
    // nested interface
    public interface NestedInterface{
        public boolean isOdd(int num);
    }
}
// the nested interface can be declared as public private protected but the top level interface has to be declared
// as to be public or the default one
// which is the only difference between this and normal interface, remaining all standards are same for both

class B implements A.NestedInterface{

    @Override
    public boolean isOdd(int num) {
        return (num & 1) == 1;
    }
}
