package Constructors;

class Student{
    String name;
    int rollNumber;
    int age;
}
public class Test {
    public static void main(String[] args) {
        // Without constructors
        // assign values manually
        Student s2 = new Student(); // with this statement executes, java automatically calls the constructors Student()
        s2.name = "Ram";
        s2.age  = 19;
        s2.rollNumber = 996;
    }
}
// A Constructor in Java is a special method that is automatically called when we create an object of a class. It is mainly used to initialize the objects (assign initial values to variables).

// Constructor name must be exactly the same as the class name.
// Constructor does not have any return type, not even void.
// Constructor is automatically called when an object is created.
// Constructors are used to initialize instance variables.
// Constructors can be overloaded.
// Constructors cannot be inherited.
// Constructors cannot be overridden.
// Constructors can have access modifiers like public, private, and protected.