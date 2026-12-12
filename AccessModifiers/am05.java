package AccessModifiers;

public class am05 {
    public static void main(String[] args) {
        Child c = new Child();
        c.display();
    }
}
// protected members are accessible:
// 1. Within the same class.
// 2. Within the same package.
// 3. In subclasses located in different packages.
// This modifier is particularly useful in Inheritance.

class Parent {
    protected int marks = 90;
}
class Child {
    public void display() {
        Parent p = new Parent();
        System.out.println(p.marks);
    }
}
//Both classes belong to the same package.


// Different Package using Inheritance
// Parent.java
// package A;
// public class Parent {
//     protected int marks = 90;
// }

// Child.java
// package B;
// import A.Parent;
// public class Child extends Parent {
//     public void display() {
//         System.out.println(marks); // 90
//     }
// }

// Because Child extends Parent, and marks is protected.

// Important interview point:
// In a different package, protected members are accessible through inheritance,
//  subject to Java's protected-access rules. A subclass cannot simply access 
// the protected member through an arbitrary parent-class object.