package AccessModifiers;

public class am03 {
    public static void main(String[] args) {
        Student s = new Student();
        // System.out.println(s.age); // ERROR
        // s.display(); // ERROR
        s.show(); // 19
    }
}
// private members can only be accessed inside the same class.
// They cannot be directly accessed outside that class, even by child classes.

class Student{
    private int age = 19;
    private void display(){
        System.out.println(age);
    }
    public void show(){
        display();
    }
}

// Why do we use private?
// To achieve Data Hiding and Encapsulation.
// We don't want external classes to directly modify sensitive data.

// IMP**
// Interview Point: Private members are not directly accessible in subclasses.