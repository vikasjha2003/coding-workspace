public class constructors {
    public static void main(String[] args) {
        Student s1 = new Student();
        System.out.println(s1.age);
    }
}

class Student {
    Integer age;
    String name;

    public Student() { // Constructor
        // The below given method is called constructor chaining, it is a way to write clean java code 
        this(0);   // calls the appropriate constructor
        System.out.println("This is first");
    }
    public Student(int age) {
        this(age,"No Name");
        System.out.println("This is second");
    }
    public Student(int age , String name) { // parameterized constructor
        this.age = age;
        this.name = name;
        System.out.println("This is third");
    }
}