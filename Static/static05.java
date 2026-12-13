package Static;

public class static05 {
    
}
// Interview Ques
// Q1 Why is the main method static in Java?
// Because JVM needs to call the main method without creating an object of the Main class

// Q2. Can we overload static methods?
// Yes

// Q3. Can we override static methods?
// Static methods cannot be overridden in the normal runtime-polymorphism sense. 
// If a subclass defines a static method with the same signature, it is called method hiding.

// Q6. Can we create an object inside a static block?
// Yes!

// Remember These 5 Points
// 1. static belongs to the class, not an individual object.
// 2. Static variables are shared among all objects.
// 3. Static methods can be called without creating objects.
// 4. Static methods cannot directly access non-static members.
// 5. Static blocks execute once when the class is initialized.