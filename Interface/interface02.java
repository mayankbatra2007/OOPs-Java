package Interface;

public class interface02 {
    public static void main(String[] args) {
        Dog d = new Dog();
        d.sound();
        d.eat();
    }
}
// Default Methods in Interface

// But Java 8 introduced default methods.
// A default method is a method inside an interface that already has a body.

interface Animal{
    void sound();
    default void eat(){
        System.out.println("Animal is eating");
    }
}
class Dog implements Animal{
    public void sound(){
        System.out.println("Dog barks");
    }
}
// sound() is an abstract method, so Dog must implement it.
// eat() is a default method, so Dog gets its implementation automatically.
// Dog can use eat() without overriding it.

// Can we override a default method?
// Yes!


// Notes for Revision
// - Default methods were introduced in Java 8.
// - They have a method body.
// - They are inherited by implementing classes.
// - They can be overridden.
// - They help add new methods to existing interfaces without forcing every implementing class to implement them.