package Final;

public class final01 {
    public static void main(String[] args) {
        final int age = 19;
        System.out.println(age);
        // age = 20; // ERROR

        final int marks;
        marks = 99;
        System.out.println(marks);
        // declare and intialise later
    }
}
// The final keyword in Java is used to restrict modification.

// final means something cannot be changed

// 3 use
// final var
// final method
// final class

// final var
// A variable declared using final can be assigned a value only once.

