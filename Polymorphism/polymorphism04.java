package Polymorphism;

public class polymorphism04 {
    
}
// POLYMORPHISM IN JAVA

// Definition:
// Polymorphism means one name, many forms.
// It allows one method or reference to behave in different ways.

// TYPES:

// 1. COMPILE-TIME POLYMORPHISM
// - Also called Static Polymorphism.
// - Achieved using Method Overloading.
// - Method resolution happens at compile time.
// - Same method name but different parameters.
// - Inheritance is not compulsory.
// - Also called Early Binding.

// 2. RUN-TIME POLYMORPHISM
// - Also called Dynamic Polymorphism.
// - Achieved using Method Overriding.
// - Method resolution happens at runtime.
// - Requires inheritance.
// - Parent and child classes have the same method signature.
// - Also called Late Binding.

// DYNAMIC METHOD DISPATCH:
// - Mechanism of resolving overridden method calls at runtime.
// - Actual object determines which method executes.
// - Reference type determines which methods can be accessed.

// IMPORTANT RULES:
// - Overloading: Different parameters.
// - Overriding: Same parameters.
// - Return type alone cannot overload a method.
// - Static methods cannot be overridden.
// - Private methods cannot be overridden.
// - Final methods cannot be overridden.
// - Constructors cannot be overridden.
// - @Override annotation helps verify overriding.

// Overloading = Same method name + Different parameters.
// Overriding = Same method signature + Parent-child inheritance.
// Dynamic Method Dispatch = Actual object decides which overridden method executes at runtime