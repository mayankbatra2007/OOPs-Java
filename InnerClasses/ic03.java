package InnerClasses;

public class ic03 {
    public static void main(String[] args) {
        Outer obj = new Outer();
        obj.display();
    }
}
// Local Inner Class
// A class declared inside a method, constructor, or block is called a Local Inner Class.

// IMP**
// - It is declared inside a method.
// - Its scope is limited to that method or block.
// - We cannot access it outside that method.
// - It can access local variables that are final or effectively final.

class Outer{
    void display(){
        int x = 100;
        // Local Inner class
        class Inner{
            void show(){
                System.out.println("value: "+x);
            }
        }
        Inner obj = new Inner();
        obj.show();
        // x  = 20 ERROR
    }
}
// A local variable is effectively final when its value is not changed after initialization.
// Because the local inner class can access local variables only when they are final or effectively final.