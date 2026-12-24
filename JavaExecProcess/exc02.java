package JavaExecProcess;

public class exc02 {
    public static void main(String[] args) {
        
    }
}
// JVM stands for Java Virtual Machine.
// JVM is a virtual machine that provides the environment to execute Java bytecode.
// - Java compiler converts Java code into bytecode.
// - JVM executes that bytecode.
// - JVM makes Java platform-independent.

// Why do we need JVM?
// Suppose you write Java code on Windows and want to execute it on Linux.
// Normally, different operating systems have different machine instructions.
// Java solves this problem through JVM.

// Important responsibilities of JVM
// 1. Class Loading: Loads .class files into memory.
// 2. Bytecode Verification: Checks whether bytecode is valid and follows JVM safety rules.
// 3. Memory Management: Manages memory for objects and other runtime data.
// 4. Execution: Executes bytecode using the interpreter and JIT compiler.
// 5. Garbage Collection: Automatically removes objects that are no longer reachable.

// Interview point: JVM is platform-dependent because each operating system needs its own JVM implementation.