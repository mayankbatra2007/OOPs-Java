package Exceptions;
import java.io.FileReader;
import java.io.IOException;

public class exc07 {
    static void fileRead() throws IOException {
        FileReader file = new FileReader("data.txt");
        System.out.println("File opened");
        file.close();
    }
    public static void main(String[] args) {
        try{
            fileRead();
        }
        catch(IOException e){
            System.out.println("File could not be opened");
        }
    }
}
// Throws Keyword
// throws keyword is used in a method declaration to indicate that the method may pass an exception to its caller.

// How does it work?
// 1. readFile() may generate an IOException.
// 2. We declare this possibility using throws IOException.
// 3. The responsibility of handling the exception is passed to the calling method.
// 4. The main method handles it using try-catch.

// | throw | throws |
// | Used to explicitly throw an exception | Used to declare possible exceptions |
// | Used inside a method/block | Used in method declaration |
// | Followed by an exception object | Followed by exception class names |
// | Throws one exception object at a time | Can declare multiple exceptions |

// Most important interview question:
// Can we use multiple exceptions with throws?
// Yes!
// void readData() throws IOException, SQLException {}