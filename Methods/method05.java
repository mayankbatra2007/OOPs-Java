package Methods;

public class method05 {
    public static void main(String[] args) {
        String name = "Java";
        change(name);
        System.out.println(name); // java

        StringBuilder name2 = new StringBuilder("Hello");
        change(name2); // ref to the same Object
        System.out.println(name2); // Hello Java
    }
    static void change(String str) {
        str = "Python";
    }
    // method receives a copy of the reference.
    // str = "Python" makes the local reference point to another String.

    static void change(StringBuilder sb){
        sb.append("Java");
    }
}
// Mutability with Methods
// Java always uses pass by value.
// When passing an object to a method, Java passes a copy of the reference value.

// IMP**
// Remember this rule:
// - Modifying the object through a reference can affect the original object.
// - Reassigning the local reference does not change the caller's reference.