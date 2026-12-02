package Constructors;

class Animal {
    Animal() {
        System.out.println("Animal Constructor");
    }
}
class Dog extends Animal {
    Dog() {
        super(); // calls parent class constructor
        System.out.println("Dog Constructor");
    }
}

public class Test05 {
    public static void main(String[] args) {
        Dog d = new Dog();
    }
}
