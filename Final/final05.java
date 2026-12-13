package Final;
// import Abstraction.*;

public class final05{
    public static void main(String args[]){
        final Student s1 = new Student("Mayank");
        s1.name = "Rahul";
        System.out.println(s1.name);

        // s1 = new Student("Rahul"); // ERROR
    }
}
class Student{
    String name;
    Student(String name){
        this.name = name;
    }
}
// Final with Reference Variables (Important!)

// When a reference variable is declared final, we cannot assign it to another object.
// However, we can modify the object's internal state if the object itself allows modification.