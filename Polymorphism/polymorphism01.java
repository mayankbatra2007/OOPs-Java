package Polymorphism;

public class polymorphism01 {
    
}
// Polymorphism means one name, many forms.

// In Java, Polymorphism allows a single method name or multiple
// or ref to behave diff in diff situation

// Person
// College -> Student
// Hone -> son

// In Java same method name can perform diff operations
// depending on the args or the actual object

// Types of Polymorphism
// There are two main types:

// Compile-Time Polymorphism (Static Polymorphism)
// Run-Time Polymorphism (Dynamic Polymorphism)

// Compile-Time Polymorphism (Method Overloading)
// When muliple methods same name and diff params in the same class
// the compiler decides which method to execute
// Important: The compiler decides which method to call based on the arguments.
// Rules of Method Overloading
// Methods can be overloaded by changing:
// 1. Number of parameters.
// 2. Data types of parameters.
// 3. Order of parameters (when their types differ).

class Calculator{
    // method 1
    int add(int a, int b){
        return a + b;
    }
    // method 2
    int add(int a, int b, int c){
        return a + b + c;
    }
    // method 3
    double add(double a, double b){
        return a + b;
    }
    public static void main(String args[]){
        Calculator obj = new Calculator();
        System.out.println(obj.add(10, 20)); // select method having two integers
        System.out.println(obj.add(10, 20, 30)); // select method havong three integers
        System.out.println(obj.add(10.5, 20.5)); // select methiod accept double as params
    }
}


// Can we overload methods by changing only the return type?
// Answer: NO.
// Because both methods have exactly the same name and parameter list. Java cannot distinguish them based only on the return type.
