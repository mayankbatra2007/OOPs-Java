package Exceptions;

public class exc01 {
    public static void main(String[] args) {
        int a = 10;
        int b = 0;

        int res = a / b;
        System.out.println(res);
        System.out.println("Program completed");

        // Exception in thread "main" java.lang.ArithmeticException: / by zero
    }
}
// Exception
// is an unwanted event or error that occurs during program execution 
// and interrupts the normal flow of the program.

// Exception in thread "main" java.lang.ArithmeticException: / by zero
// java tried div by zero
// div by zero not allowed
// ArithmeticException
// remaining statements not executed

// Now Exception Handling comes in
// - Prevent unexpected program termination.
// - Handle runtime errors gracefully.
// - Maintain the normal flow of the program.
// - Display meaningful error messages.