public class objects {
    Student s1 = new Student();
    // what will be the size of s1 object?
    // in java size is calculated as size of all its members + 12 byte + padding till ceil multiple of 8.
    // for s1 it will be 4(age) + 4(roll number) + 8(object metadata) + 4(class pointer) = 20
    // 4 padding will be added to round up to next multiple of 8 so final size will be 24 bytes.
}

// Java is always call by value, no call by reference in java
// for non primitive it may appear as call by reference but its call by value. (value of refence is being copied)

// Take a look at shallow copy and deep copy

class Student {
    int age;
    int rollNumber;

}
