package Interface;

public class interface01 {
    public static void main(String[] args) {
        Dog d = new Dog();
        d.sound();
    }
}
// class -> blueprint for objects
// interface -> blueprint for object
// interface -> abstract methods and static constants


// Interface
// An interface is a blueprint of a class that defines what a class must do, but generally does not specify how it should do it.
// contains abstract methods
// class implements an interface using the implements keyword
// a class must provide implementaion for all abstract methods(unless the class is abstract)

interface Animal{
    void sound();
}
class Dog implements Animal{
    public void sound(){
        System.out.println("Dog barking");
    }
}

// Notes
// we cannot create object of an interface
// use implements keyword
// interface methods are public abstarct by default
// interface var are public static final by default
// a class can implements multiple interfaces