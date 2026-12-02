package Constructors;
class Student {
    String name;
    int age;

    // Constructor 1
    Student() {
        name = "Unknown";
        age = 0;
    }
    // Constructor 2
    Student(String n) {
        name = n;
        age = 18;
    }
    // Constructor 3
    Student(String n, int a) {
        name = n;
        age = a;
    }
    void display() {
        System.out.println(name + " " + age);
    }
}
public class Test03 {
    public static void main(String[] args) {
        Student s1 = new Student();
        Student s2 = new Student("Rahul");
        Student s3 = new Student("Aman", 20);

        s1.display();
        s2.display();
        s3.display();
    }
}
// Constructor Overloading
// When a class has multiple constructors with different parameter lists, it is called Constructor Overloading.