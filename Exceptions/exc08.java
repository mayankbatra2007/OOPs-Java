package Exceptions;

import java.io.FileReader;
import java.io.IOException;

public class exc08 {
    // try with resource
    public static void main(String[] args) {
        try (FileReader file = new FileReader("data.txt")) {
            System.out.println("File opened!");
        }
        catch (IOException e) {
            System.out.println("Error occurred!");
        }
        //That's it!Java automatically closes the file after the try block finishes.
    }
    // without try with resource
    public static void main() {
        FileReader file = null;
        try {
            file = new FileReader("data.txt");
            System.out.println("File opened!");
        }
        catch (IOException e) {
            System.out.println("Error occurred!");
        }
        finally {
            try {
                if (file != null) {
                    file.close();
                }
            }
            catch (IOException e) {
                System.out.println("Error closing file!");
            }
        }
    }
}
// Try-With-Resources
// It automatically closes resources after their use.

// Examples of resources:
// - FileReader
// Previously, we used finally to close resources manually.

// Important Points
// 1. Resource must implement AutoCloseable (or its subinterface Closeable).
// 2. Resources are automatically closed.
// 3. We don't need to manually call close().
// 4. Resources are closed even if an exception occurs.
// 5. Multiple resources can be declared in one try-with-resources statement.