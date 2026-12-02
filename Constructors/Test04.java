package Constructors;
class Student {
    String name;
    int age;

    Student() {
        this("Unknown", 18);// calls parameterized constructor
    }
    Student(String name, int age) { // parameterized const intialise object
        this.name = name;
        this.age = age;
    }
    void display() {
        System.out.println(name + " " + age);
    }
}
public class Test04 {
    public static void main(String[] args) {
        Student s1 = new Student();// calls no argument constructor

        s1.display();
    }
}
// Constructor Chaining using this()

// One constructor can call another constructor of the same class using this()