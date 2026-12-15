package Interface;

public class interface04 {
    public static void main(String[] args) {
        Child c = new Child();

        c.height();
        c.nature();
    }
}
// Multiple Inheritance in Java

// Multiple inheritance means one class inherits properties and methods from multiple parent classes.
// Java does not support multiple inheritance using classes.

// Diamond Problem.


//  Interfaces Achieve Multiple Inheritance
interface Father {
    void height();
}
interface Mother {
    void nature();
}

class Child implements Father, Mother {
    public void height() {
        System.out.println("Height inherited from Father");
    }
    public void nature() {
        System.out.println("Nature inherited from Mother");
    }
}
// Child implements Father.
// Child implements Mother.
// Child provides implementations for both interfaces.
// This is how Java achieves multiple inheritance through interfaces.