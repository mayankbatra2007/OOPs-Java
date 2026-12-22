package WarpperClasses;

public class wc01 {
    public static void main(String[] args) {
        
    }
}
// Wrapper Classes
// we have primitive data types that store simple values
// int age = 19;

// But sometimes, we need to use these primitive values as objects
// Java provides special classes called Wrapper Classes that convert primitive data types into objects

// Wrapper Classes wrap primitive values inside an object
// Primitive -> int num = 10; store primitive value
// Wrapper -> Integer num = 10; store an integer object ref'

// need of Wrapper Classes ??

// Reason 1: Collections Framework
// Java collections like ArrayList, HashSet and HashMap work with objects, not primitive types.

// Reason 2: Wrapper classes provide useful methods
// String str = "100";
// int num = Integer.parseInt(str);
// System.out.println(num + 50); // 150

// Reason 3: They can represent null
// Primitive types cannot store null
// Integer b = null; // Valid