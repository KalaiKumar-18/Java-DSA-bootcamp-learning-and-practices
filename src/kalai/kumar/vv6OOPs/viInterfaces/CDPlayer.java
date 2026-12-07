package kalai.kumar.vv6OOPs.viInterfaces;

public class CDPlayer implements media{

    @Override
    public void start() {
        System.out.println(" Start music");
    }

    @Override
    public void stop() {
        System.out.println(" Stop music ");
    }
}
