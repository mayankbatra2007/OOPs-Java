package Inheritance;

public class Inheritance02 {
    public static void main(String[] args) {
        Dog d = new Dog();
        d.eat(); // Inherited method
        d.bark(); // Own Method
    }
}
class Animal{
    void eat(){
        System.out.println("Animal Eating");
    }
}
class Dog extends Animal{
    void bark(){
        System.out.println("Dog Barking");
    }
}

// Important: Java supports single inheritance with classes. A class cannot extend multiple classes