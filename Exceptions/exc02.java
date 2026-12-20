package Exceptions;
import java.io.FileReader;
import java.io.IOException;

public class exc02 {
    public static void main(String[] args) {
        try{
            FileReader file = new FileReader("data.txt");
            file.close();
        }
        catch(IOException e){
            System.out.println("File Not found");
        }
        // Java requires us to handle the possibility of an IOException
        // file does not exist
    }
    public static void main(){
        int[] arr = {10,20,30};
        System.out.println(arr[5]);
        // ArrayIndexOutOfBoundsException
    }
}
// Types of Exceptions
// Exception Hierarchy
// Java has a parent class called Throwable
        //          Object
        //             |
        //         Throwable
        //         /       \
        //      Error     Exception
        //                  |
        //          ----------------
        //          |              |
        //   Checked Exception  RuntimeException
        //                         |
        //                  Unchecked Exception

// Checked Exceptions
// These exceptions are checked by the compiler at compile time.
// - Handle them using try-catch.
// - Declare them using throws.
// - IOException
// - SQLException
// - ClassNotFoundException
// - FileNotFoundException

// Unchecked Exceptions
// These exceptions occur at runtime
// The compiler does not force us to handle them.
// Exception	        Reason
// ArithmeticException	Division by zero
// NullPointerException	Accessing methods on null
// ArrayIndexOutOfBoundsException	Invalid array index
// NumberFormatException	Invalid string-to-number conversion
// StringIndexOutOfBoundsException	Invalid string index

// Errors
// Errors represent serious problems that applications generally cannot handle normally
// - OutOfMemoryError
// - StackOverflowError

// | Checked Exception | Unchecked Exception | Error |
// | Compile-time checking | Runtime | Runtime |
// | Must handle or declare | Handling not compulsory | Generally not handled |
// | IOException | NullPointerException | StackOverflowError |