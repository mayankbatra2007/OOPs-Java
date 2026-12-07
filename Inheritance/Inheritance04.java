package Inheritance;

public class Inheritance04 {
    
}
// What is method overriding?
// Method overriding occurs when a child class 
// provides its own implementation of a method 
// that is already defined in its parent class.

// Same method name, same parameters, but different implementation in the child class

// Consider an Animal class.
// - Animal makes a sound.
// - Dog barks.
// - Cat meows.
// All animals have the same behaviour (sound), but each performs it differently.

class Animal{
    void sound(){
        System.out.println("Animal makes sound");
    }
}
class Dog extends Animal{
    @Override 
    void sound(){
        System.out.println("Dog barks");
    }
}

// @Override is an annotation used to indicate that a method is intended to override a parent class method.



// Rules of method overriding
// 1. Inheritance must exist.
// 2. Method name must be the same.
// 3. Parameter list must be the same.
// 4. Return type must be the same or covariant (a compatible subtype).
// 5. Access level cannot be more restrictive than the parent method.
// 6. final methods cannot be overridden.
// 7. private methods are not overridden.
// 8. Static methods are hidden, not overridden.

// Method Overloading	Method Overriding
// Same method name	Same method name
// Different parameters	Same parameters
// Usually in same class	Requires inheritance
// Compile-time polymorphism	Runtime polymorphism
// Return type alone cannot distinguish overloads	Compatible return type required