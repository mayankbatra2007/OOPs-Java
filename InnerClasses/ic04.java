package InnerClasses;

public class ic04 {
    public static void main(String[] args) {
        Animal obj = new Animal() {
            @Override
            void sound() {
                System.out.println("Dog barks");
            }
        };
        obj.sound();
    }
}
// Anonymous Inner Class
// An Anonymous Inner Class is a class without a name that is declared and instantiated in a single expression.

// It is generally used when we need to implement an interface or override a class method for one-time use.

// Important points:
// - It has no class name.
// - We cannot create its constructor.
// - It is declared and instantiated together.
// - It is useful for one-time implementation.

abstract class Animal {
    abstract void sound();
}

// - Member Inner Class → Inside class, without static.
// - Static Nested Class → Inside class, with static.
// - Local Inner Class → Inside method.
// - Anonymous Inner Class → Class without a name.
