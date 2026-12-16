package oops.pillars;

/*
In Java we have 4 type of Access Modifiers which are as follows ->
    1. Private -> can only be accessed within the class
    2. Default -> Can be accessed by other files within the same package
    3. Protected -> Can be inherited by other class but not directly accessed
    4. Public -> Can be openly accessed
*/

public class encap {
    public static void main(String[] args) {
        Student s1 = new Student(23,1350,"Vikas");
        System.out.println(s1.getAge());
        s1.studentEntry();
        System.out.println(Student.collegeName);
    }
}

class Student {
    private int age;
    private String name;
    private int rollNumber;
    public static final String collegeName = "GLBITM";

    Student() {
        this(0);
    }

    Student(int age) {
        this(age,0);
    }

    Student(int age, int rollNumber) {
        this(age, rollNumber, "No Name");
    }

    Student(int age, int rollNumber, String name) {
        this.age = age;
        this.rollNumber = rollNumber;
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void studentEntry() {
        System.out.println("Student name -> " + name + " and roll number -> " + rollNumber);
    }
}