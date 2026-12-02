package Methods;

public class method02 {
    public static void main(String[] args) {
        int r1 = add(2, 3);
        int r2 = add(2,3,4);
        System.out.println(r1+r2);
    }
    // compile time polymorphism
    static int add(int a, int b){
        return a + b;
    }
    static int add(int a, int b, int c){
        return a + b + c;
    }
}
// Method Overloading
// Creating multiple methods with same name , but diff params list in the same class
// same method name + diff params = method overloading
// eg of Compile time Polymorphism

// 1. Diff no of params
// 2. diff datatype
// 3. diff order of params

// Important: Can We Overload Methods by Changing Only Return Type?
// No!