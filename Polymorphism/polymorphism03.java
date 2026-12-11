package Polymorphism;

public class polymorphism03 {
    public static void main(String[] args) {
        Parent obj; // ref type of parent, no object created
        obj = new Parent(); // actual object parent
        obj.show(); // parent method exec

        obj = new Child(); // now same ref points to child object
        obj.show(); // child method exec
    }// called dynamic method dispatch
}
// Dynamic Method Dispatch

// process through which a call to an overriden method is resolved
// at runtime based on actual object reather than the ref type

class Parent{
    void show(){
        System.out.println("Parent class");
    }
}
class Child extends Parent{
    @Override
    void show(){
        System.out.println("Child class");
    }
}

// IMP**
// ref type decides what u can access, but the actual object decides which overriden method exec

// Animal 
// eat method()
// Dog
// bark method()
// eat method()

// Animal a = new Dog();
// a.eat();
// a.bark()
// no error

// Because the reference type is Animal, and Animal doesn't have a bark() method.
// Even though the actual object is Dog, the reference type controls which methods can be accessed.

// Dog d = new Animal();
// error
// A parent object cannot be directly assigned to a child reference.

// @Override is an annotation that tells the compiler that we intend to override a parent class method.
// It helps detect mistakes.