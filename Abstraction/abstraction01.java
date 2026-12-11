package Abstraction;

public class abstraction01 {
    public static void main(String[] args) {
        Dog d = new Dog();
        d.sound();
        d.eat();

        Cat c = new Cat();
        c.sound();
        c.eat();
    }
}
// What is Abstraction?
// abstraction is the process of hiding internal implementation details
// and showing only the essential functionality to the user

// You don't need to understand the internal engine mechanism to drive the car.

// how to achieve abstraction ?
// 1. Abstract class
// 2. Interface

// Abstract class
// declared using the abstract keyword
// it can contain
// abstract methods(methods without a body)
// concreet methods(method with a body)
// constructors
// vars
// static methods

// abtract method
// that has method declartion
// no method body
// the abstract keyword

// The child class must provide its implementation unless the child class is also abstract.

abstract class Animal{
    abstract void sound(); // abstract method

    // concrete method
    void eat(){
        System.out.println("Animal is Eating");
    }
}
class Dog extends Animal{
    // Implementing abstract method
    @Override
    void sound(){
        System.out.println("Dog Barks");
    }
}
class Cat extends Animal{
    @Override
    void sound(){
        System.out.println("Cat meows");
    }
}
// Abstract Animal class
// It defines that every animal must have a sound() method.
// But we don't know how every animal makes a sound.

// IMP**
// - Abstract classes cannot be instantiated.
// - Abstract classes can have constructors.
// - Abstract classes can have abstract and non-abstract methods.
// - A child class must implement inherited abstract methods unless it is also abstract.
// - Abstract classes can have instance variables.

// IMP**
// Why can't we create an object of an abstract class?
// Because an abstract class may contain incomplete methods.
// Java doesn't allow us to directly create an object of such a class.

// However, we can create a parent reference pointing to a child object:
// Animal a = new Dog();
// a.sound();