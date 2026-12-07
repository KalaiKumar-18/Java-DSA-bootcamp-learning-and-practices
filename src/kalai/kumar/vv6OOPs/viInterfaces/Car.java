package kalai.kumar.vv6OOPs.viInterfaces;

public class Car implements engine,Brake,media {

    int n = 30;

    @Override
    public void brake() {
        System.out.println(" I brake like a normal car ");
    }

    @Override
    public void start() {
        System.out.println(" I Start engine like a normal car ");
    }

    @Override
    public void stop() {
        System.out.println(" I stop engine like a normal car ");
    }

    @Override
    public void acc() {
        System.out.println(" I accelerate like a normal car ");
    }
}
