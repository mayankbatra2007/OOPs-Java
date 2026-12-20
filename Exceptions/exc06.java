package Exceptions;

public class exc06 {
    public static void main(String[] args) {
        int age = 16;
        try{
        if(age < 18){
            throw new ArithmeticException("Not Eligible");
        }
        }
        catch(ArithmeticException e){
            System.out.println(e.getMessage());
        }
        System.out.println("Eligible to vote");
    }
}
// Throw Keyword
// throw keyword is used to explicitly throw an exception

// in simple words, we can create an exception ourselves when a particular condition is not satisfied

// - throw explicitly generates an exception.
// - getMessage() returns the exception message.
// Remember: throw is used to throw an exception explicitly.