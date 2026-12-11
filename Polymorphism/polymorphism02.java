package Polymorphism;

public class polymorphism02 {
    public static void main(String[] args) {
        Animal a1 = new Dog();
        Animal a2 = new Cat();

        a1.sound(); // dog method call
        a2.sound(); // cat method call

        // Animal ref type(parent class)
        // new Dog() actual object(child class)
        // this is called Dynamic Method Dispatch
    }
}

// Run-Time Polymorphism (Method Overriding)

// when a child class provide its own implementation of a method
// already defined in parent class, is called method overiding
// The method that gets executed is decided at runtime based on the actual
// object.

class Animal {
    void sound() {
        System.out.println("Animal makes sound");
    }
}

class Dog extends Animal {
    @Override
    void sound() {
        System.out.println("woof");
    }
}

class Cat extends Animal {
    @Override
    void sound() {
        System.out.println("meow");
    }
}