package InnerClasses;

public class ic01 {
    public static void main(String[] args) {
        // Create outer object
        Outer obj = new Outer();

        // create inner object
        Outer.Inner in = obj.new Inner();
        in.display();
    }
}
// Member Inner Class (Non-static Inner Class)
// A class declared inside another class but outside any method is called a Member Inner Class.

// IMP**
// it is declared without static keyword
// it can access all members of the outer class, including private data members
// we need an object of the outer class to create its object

class Outer{
    private int x = 100;
    // Member inner class
    class Inner{
        void display(){
            System.out.println("Value of x : "+ x);
        }
    }
}
// Object Creation
// Outer obj = new Outer();
// Create an object of the outer class

// Outer.Inner in = obj.new Inner();
// creates an inner class object using the outer object