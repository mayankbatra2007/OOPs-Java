package AccessModifiers;

public class am06 {
    public static void main(String[] args) {
        
    }
}
// ACCESS MODIFIERS IN JAVA

// Access modifiers control the visibility of classes,
// variables, methods and constructors.

// 1. PUBLIC:
//    - Accessible from anywhere.
//    - Highest accessibility.

// 2. PRIVATE:
//    - Accessible only within the same class.
//    - Used for data hiding and encapsulation.
//    - Access through getters and setters.

// 3. PROTECTED:
//    - Accessible within the same package.
//    - Accessible in subclasses from different packages.
//    - Useful in inheritance.

// 4. DEFAULT:
//    - No keyword required.
//    - Accessible only within the same package.
//    - Also called package-private.

// IMPORTANT:
// - Top-level classes support public and default only.
// - Private members cannot be directly accessed outside
//   their own class.
// - Protected access across packages requires inheritance.