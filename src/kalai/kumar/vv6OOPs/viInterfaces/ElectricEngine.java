package kalai.kumar.vv6OOPs.viInterfaces;

public class ElectricEngine implements engine{
    @Override
    public void start() {
        System.out.println(" Start Electric Engine ");
    }

    @Override
    public void stop() {
        System.out.println(" Stop Electric Engine ");
    }

    @Override
    public void acc() {
        System.out.println(" Accelerate Electric Engine ");
    }

    @Override
    public void brake() {
        System.out.println(" Brake applied in Electric Engine car ");
    }
}
