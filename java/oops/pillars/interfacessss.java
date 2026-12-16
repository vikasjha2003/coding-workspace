package oops.pillars;

// static , private and final methods can't be overridden, think why yourself

public class interfacessss {
    Car fc = new fuelCar();
}

interface Car {
    void start();

    void accelrate(); // equivalent of pure virtual function in cpp
    
    void brake();
}

class fuelCar implements Car {
    @Override
    public void start() {
        System.out.println("Fuel Car is starting...");
    }
    @Override
    public void accelrate() {
        System.out.println("Fuel Car is accelerating...");
    }
    @Override
    public void brake() {
        System.out.println("Fuel car is braking...");
    }
}