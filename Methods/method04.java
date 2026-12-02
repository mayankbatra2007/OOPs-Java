package Methods;
public class method04 {
    public static void main(String[] args) {
        // Mutable Objects
        StringBuilder sb = new StringBuilder("Hello");
        System.out.println(sb);
        sb.append(" Java");
        System.out.println(sb);

        // Immutable Objects
        String str = "Hello";
        str.concat(" Java");
        System.out.println(str);
        // concat() method creates a new String instead of modifying the existing String.
    }
}
// Mutability
// Mutability refers to whether an object's state or data can be changed after it has been created.

// Mutable
// Immutable

// Mutable Objects
// An object whose internal state can be changed after creation is called a mutable object
// StringBuilder, ArrayList, and arrays.

// Immutable Objects
// An object whose state cannot be changed after creation is called an immutable object.