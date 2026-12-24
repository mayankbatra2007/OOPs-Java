package JavaExecProcess;

public class exc01 {
    public static void main(String[] args) {
        System.out.println("Hello java");
    }
}
// First understand how Java code executes
// The computer does not directly understand this Java code. It understands machine-level instructions.
// 1. Main.java
// Java source code (.java)
// javac compiler
// 2. Main.class
// Bytecode (.class)
// Class Loader
// 3. JVM
// Loads, verifies and executes bytecode
// Interpreter
// Executes bytecode instruction by instruction
// And / or
// JIT Compiler
// Compiles frequently executed code into native machine code
// 4. Machine Code Execution
// CPU executes instructions