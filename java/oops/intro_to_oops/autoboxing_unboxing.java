package oops.intro_to_oops;

public class autoboxing_unboxing {
    public static void main(String[] args) {
        // Autoboxing
        // int x = 10;
        // Integer y = x;  // autoboxing

        // System.out.println(x);
        // System.out.println(y);  // unboxing

        // //Unboxing
        // Integer a = 20; // Autoboxing
        // int b = a; // unboxing

        // System.out.println(a); // unboxing
        // System.out.println(b);  

        // int x = 50;
        // printInteger(x);

        // Integer a = 10;
        // Integer b = 20;

        // int sum = a.intValue() + b.intValue();
        // System.out.println(sum);

        Integer x = null;
        int y = x; // Null pointer exception since primitive int can not have a null vaalue.

        System.out.println(y);
    }
}
