package Exceptions;

public class exc03 {
    public static void main(String[] args) {
        try{
            int a = 10;
            int b = 0;
            int res = a / b;
            System.out.println(res);
        }
        catch(ArithmeticException e){
            System.out.println("Cannot div by zero");
        }
        System.out.println("Program completed");
    }
}
// Try and Catch Blocks
// These are used to handle exceptions.

// try {
//     // Code that may generate an exception
// }
// catch (Exception e) {
//     // Code to handle the exception
// }

// Working
// 1. Java enters the try block.
// 2. It encounters division by zero.
// 3. An ArithmeticException occurs.
// 4. Java skips the remaining statements inside try.
// 5. Java searches for a matching catch block.
// 6. The catch block handles the exception.
// 7. Execution continues after the catch block.

// IMP**: The catch block executes only when a matching exception occurs in the try block