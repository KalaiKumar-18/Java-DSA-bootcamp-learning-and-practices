package kalai.kumar.vv6OOPs.viInterfaces;

public class PowerEngine implements engine{

    @Override
    public void start() {
        System.out.println(" Start Power Engine ");
    }

    @Override
    public void stop() {
        System.out.println(" Stop Power Engine ");
    }

    @Override
    public void acc() {
        System.out.println(" Accelerate Power Engine ");
    }

    @Override
    public void brake() {
        System.out.println(" Brake applied in power engine car ");
    }
}
