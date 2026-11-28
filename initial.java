public class initial {
    public static void main(String[] args) {
        Car1 c1 = new Car1();
        c1.color = "black";
        c1.brand = "Toyota";
        c1.speed = 0;
        c1.modelYear = 2026;

        c1.start();
        c1.stop();
    }
}
// Car1 c1 = new Car1()
// Car1 -> Ref Type
// c1 -> Ref Var
// new Car1() -> Creates an Object
// new -> keyword -> creates an Object at runtime and invoke its constructor
// c1 -> hold ref to that object

// .(dot Op) -> access the accessible members of an object

// Stack                          Heap

// c1 ────────────────────────> Car Object 1
//                               brand
//                               color
//                               speed

// / FourPillars
// 1. Encapsulation
// Building data and members and controlling access to data
// 2. Inheritance
// Reusing and extending functionality from another class
// 3. Polymorphism
// One interface or method name can represent diff behaviors
// 4. Abstraction
// Hiding implementation Details and exposing essential functionality