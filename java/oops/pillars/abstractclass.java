package oops.pillars;

// Abstract class tells a family of objects

public class abstractclass {
    // Car car = new Car();  This is invalid since car is an abstract class
    Car car = new fuelCar();
}

abstract class Car { // if a class contain abstract methods then it must be abstract class
    void start() {
        System.out.println("Car Started...");
    }

    abstract void accelrate(); // equivalent of pure virtual function in cpp
    abstract void brake();
}

class fuelCar extends Car {
    @Override // annotation used to tell java that we are overriding the inherited method
    void accelrate() {
        System.out.println("Fuel Car is accelerating...");
    }
    @Override
    void brake() {
        System.out.println("Fuel car is braking...");
    }
}
