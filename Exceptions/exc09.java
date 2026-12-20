package Exceptions;

class InsufficientBalanceException extends Exception {
    public InsufficientBalanceException(String message) {
        super(message);
    }
}

public class exc09 {
    public static void main(String[] args) {

    }
}
// Custom Exceptions
// But sometimes we need to create our own exceptions according to application
// requirements.
// Custom Exceptions or User-Defined Exceptions

// Suppose a bank account has ₹5,000.
// A user tries to withdraw ₹7,000.
// We want to generate our own exception:
// InsufficientBalanceException

// - We create our own exception class.
// - It extends Exception, making it a checked exception.
// - super(message) passes the message to the parent Exception class.

class BankAccount {
    int balance = 5000;
    void withdraw(int amount) throws InsufficientBalanceException {
        if (amount > balance) {
            throw new InsufficientBalanceException("Insufficient balance!");
        }
        balance = balance - amount;
        System.out.println("Withdrawal successful!");
        System.out.println("Remaining balance: " + balance);
    }
}

// IMP**
// - Extend Exception to create a checked custom exception.
// - Extend RuntimeException to create an unchecked custom exception.