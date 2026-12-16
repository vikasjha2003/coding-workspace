package oops.pillars;

/*
Inheritance : Parent (Superclass) -> Child (Subclass)
*/

/* ---Types of Inheritance--- */
// Simple Inheritance
// Multi Level inheritance
// Hierarchial Inheritance
// Multiple Inheritance (Not supported in java through classess)

class Animal {
    public int age;
    Animal () {
        age = 0;
    }
    public void sound() {
        System.out.println("Animal Sound");
    }
}

// Super -> reference of parent class object

class Dog extends  Animal { // here Dog inherits Animal class
    String name;
    Dog(String name, int age) {
        this.name = name;
        super.age = age;
    }
}

public class inheritance {
    public static void main(String[] args) {
        Dog husky = new Dog("pipi",12);
        husky.sound();
    }
}
