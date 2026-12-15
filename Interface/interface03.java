package Interface;

public class interface03 {
    public static void main(String[] args) {
        Calculator.show();
    }
}
// Static Methods in Interface
// A static method belongs to the interface itself, not to the implementing class or its objects

interface Calculator{
    static void show(){
        System.out.println("Static method inside interface");
    }
}

// Can we call it using an object?
// No!

// You cannot create an interface object.
// Also, an implementing class does not inherit the interface's static method.

// | Default Method | Static Method |
// | Uses `default` keyword | Uses `static` keyword |
// | Has a method body | Has a method body |
// | Can be inherited | Not inherited |
// | Can be overridden | Cannot be overridden |
// | Called using object | Called using interface name |
// | Introduced in Java 8 | Introduced in Java 8 |