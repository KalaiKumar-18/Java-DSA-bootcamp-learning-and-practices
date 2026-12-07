package kalai.kumar.vv6OOPs.viInterfaces;

public class NiceCar {

    private engine Engine;
    private media Media = new CDPlayer();

    public NiceCar(){
        Engine = new PowerEngine();
    }

    public NiceCar(engine Engine) {
        this.Engine = Engine;
    }

    public void start(){
        Engine.start();
    }

    public void stop(){
        Engine.stop();
    }

    public void acc(){
        Engine.acc();
    }

    public void brake(){
        Engine.brake();
    }

    public void startMusic(){
        Media.start();
    }

    public void stopMusic(){
        Media.stop();
    }

    public void upgradeEngine(){
        this.Engine = new ElectricEngine();
    }
}
