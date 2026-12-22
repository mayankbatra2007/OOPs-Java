package WarpperClasses;

public class wc03 {
    public static void main(String[] args) {
        // A.
        String str = "100";
        int num = Integer.parseInt(str);
        System.out.println(num + 10);// 113 int

        // B.
        String s = "200";
        Integer num2 = Integer.valueOf(s);
        System.out.println(num2); // 200

        // D.
        int num3 = 500;
        String s2 = Integer.toString(num3);
        System.out.println(s2 + 100);// 500100

        Integer a = 10;
        Integer b = 20;
        System.out.println(a.compareTo(b));
        System.out.println(b.compareTo(a));
        System.out.println(a.compareTo(a));
    }
}
// Important Wrapper Class Methods
// A. Integer.parseInt() -> Converts a String into a primitive int.
// parseInt() returns primitive int, not Integer.

// B. Integer.valueOf() -> Converts a String or primitive integer into an
// Integer object.
// Integer.valueOf() -> returns Integer

// C. intValue() -> Integer object into primitive int.

// D. toString() -> Converts an integer into a String.
// It performs String concatenation, not mathematical addition.

// E. compareTo()-> compares two Integer objects
// - Returns negative value if the first value is smaller.
// - Returns positive value if the first value is greater.
// - Returns zero if both values are equal.

// F. Integer.max() and Integer.min()
// System.out.println(Integer.max(a, b));
// System.out.println(Integer.min(a, b));

// G. Integer.sum()
// System.out.println(Integer.sum(a, b));

// H. Integer.toBinaryString()
// System.out.println(Integer.toBinaryString(num));

