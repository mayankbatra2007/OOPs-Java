package Exceptions;

public class exc05 {
    public static void main(String[] args) {
        try {
            int result = 10 / 0;
            System.out.println(result);
        }
        catch (ArithmeticException e) {
            System.out.println("Exception handled!");
        }
        finally {
            System.out.println("Finally block executed!");
        }
    }
}
// Finally 
// finally block contains code that normally executes whether an exception occurs or not.
// It is commonly used for cleanup operations

// try {
//     // Risky code
// }
// catch (Exception e) {
//     // Exception handling
// }
// finally {
//     // Cleanup code
// }

// - Finally generally executes whether an exception occurs or not.
// - It is used for resource cleanup.
// - It can be used with try-catch or try alone.
// - It might not execute in exceptional situations such as JVM termination using System.exit()