package Methods;

public class method01 {
    public static void main(String[] args) {
        // Predefined method
        System.out.println("hello");
        int res = Math.max(10, 20);
        System.out.println(res);

        greet();
    }
    // Userdefined method
    static void greet(){ // no params , no return value
        System.out.println("hello");
    }
    static void add(int a, int b){ // params, no return value
        System.out.println(a + b);
    }
    static int getNumber(){ // no params, return value
        return 100;
    }
    static int sum(int a, int b){ // params, return value
        return a + b;
    }
}

// A method is a block of code that performs a specific task

// Syntax
// accessModifier returnType methodname(params) {
//     // Method Body

//     return value;
// }

// Types 
// 1. Predefined methods -> already providede by java libraries
// 2. User-defined methods -> method created by programmers

// 1. Eg: System.out.println("hello"); (println() -> method predifined)
// 2. Eg: static void greet() {System.out.println("hello")} -> greet() -> (user defined method)