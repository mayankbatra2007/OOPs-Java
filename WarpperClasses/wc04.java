package WarpperClasses;

public class wc04 {
    public static void main(String[] args) {
        
    }
}
// Comparing Wrapper Objects
// Integer a = 100;
// Integer b = 100;
// System.out.println(a == b); true
// System.out.println(a.equals(b)); true

// -> == compares object references.
// -> equals() compares the values.

// Mistake 1: NullPointerException during autounboxing
// Integer num = null;
// int a = num; // NullPointerException

// Mistake 2: Invalid String conversion
// String str = "Hello";
// int num = Integer.parseInt(str);
// NumberFormatException

