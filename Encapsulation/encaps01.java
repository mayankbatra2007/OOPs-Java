package Encapsulation;

public class encaps01 {
    public static void main(String[] args) {
        BankAccount ba = new BankAccount();

        // access data using getter
        System.out.println(ba.getBalance());

        //Update data using setter
        ba.setBalance(10000);

        System.out.println(ba.getBalance());
    }
}
// Encapsulation is the process of wrapping data (variables) and methods into a single unit (class) and restricting direct access to the data.
// In Java, encapsulation is commonly achieved using:
// - private data members.
// - public getter and setter methods.

// Implement
// 1. Make vars Private
// 2. use getter to get the object attribute data
// 3. use setter to set the object attribute data

// Getters and Setters
// 1 Getter method
// used to retrieve the value of a private variable

// 2 Setter method
// used to modify the value of a private var

