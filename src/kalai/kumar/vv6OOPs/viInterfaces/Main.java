package kalai.kumar.vv6OOPs.viInterfaces;

public class Main {
    public static void main(String[] args) {
        Car car = new Car();
        car.brake();
        car.start();
        car.stop();
        car.acc();
        System.out.println(car.n);

        // we can create the type of the interface as the reference type of the variable like below
        engine car1 = new Car();
        car1.brake(); // here it shows error coz engine class doesn't know about brake method which is in
        // the Brake class, though car class know about it but the reference type determines what methods they
        // can access and object type determines which one to access, show if we extend engine class with Brake
        // class the error will be gone
        car1.start();
        car1.stop();
        car1.acc();
//      car1.n; // we also can't access the variables in the car class but car object can access it

        media mediaCar = new Car();
        mediaCar.start(); // it outputs the engine start stop method - solution is to create separate classes for
        // these interfaces as well


        NiceCar car2 = new NiceCar();
        car2.start();
        car2.startMusic();
        car2.stop();
        car2.stopMusic();
        car2.acc();
        car2.brake();
        car2.upgradeEngine(); // without creating a new object we can change the part of the car engine
                   // but in that car class inorder change the music we need to change the whole car itself
        car2.start();
        car2.startMusic();
        car2.stop();
        car2.stopMusic();
        car2.acc();
        car2.brake();


    }
}
