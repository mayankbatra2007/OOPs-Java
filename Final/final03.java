package Final;

public class final03 {
    
}
// Final Method
// A method declared using final cannot be overridden by its child class

class Parent{
    final void show(){
        System.out.println("i am parent");
    }
}
class Child extends Parent{
    // @Override
    // void show(){ // ERROR
    //     System.out.println("Child");
    // }
}
// Important Notes
// - Final methods can be inherited.
// - Final methods can be overloaded.
// - Final methods cannot be overridden.
// - Constructors cannot be declared final.