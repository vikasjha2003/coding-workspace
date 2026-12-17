package oops.advanced;

// why nested class?
// 1. Helps in Logical Grouping
// 2. Better access to outer class

// static nested class
class Outer1 {
    static class Inner1 {
        void fun() {
            System.out.println("Inner 1");
        }
    }
}

// inner class
class Outer2 {
    class Inner2 {
        void fun() {
            System.out.println("Inner 2");
        }
    }
}
// The below 2 are not used much often

// local class

// Anonymous class

public class nestedClass {
    public static void main(String[] args) {
        Outer1.Inner1 staticInner = new Outer1.Inner1(); // Object of static Inner class can be made in this way
        staticInner.fun();

        Outer2 outer = new Outer2();
        Outer2.Inner2 inner = outer.new Inner2();
        inner.fun();
    }
}
