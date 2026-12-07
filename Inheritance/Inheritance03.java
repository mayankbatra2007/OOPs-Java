package Inheritance;

public class Inheritance03 {
    
}
// Types of Inheritance

// 1. Single Inheritance
// One child inherits from one parent.
// A → B
// 2. Multilevel Inheritance
// A class inherits from a child class, forming a chain.
// A → B → C
// 3. Hierarchical Inheritance
// Multiple child classes inherit from one parent.
// A → B, C
// 4. Multiple Inheritance
// One class inherits from multiple parents.
// Java does not support this through classes, 
// but it supports multiple inheritance through interfaces



// Multilevel

// class Animal{
    //   void eat(){}
// }
// class Dog extends Animal{
    //    void bark(){}
// }
// class Puppy extends Dog{
    // void weep(){}
// }
// Puppy p = new Puppy();
//         p.eat();
//         p.bark();
//         p.weep();